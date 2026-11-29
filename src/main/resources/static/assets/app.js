
// =====================================================
// APPLICATION STATE
// =====================================================

const state = {
    user: null,
    services: [],
    bookings: [],
    selectedService: null,
    csrf: null,

    citizenPage: 0,
    citizenCounts: {
        upcoming: 0,
        completed: 0
    },

    staffPage: 0,
    adminSlotPage: 0,
    adminStaffPage: 0,
    adminServices: []
};


// =====================================================
// DOM ELEMENT SELECTORS
// =====================================================

const $ = selector => document.querySelector(selector);
const $$ = selector => [...document.querySelectorAll(selector)];

const authView = $("#authView");
const appView = $("#appView");


// =====================================================
// NOTIFICATIONS
// =====================================================

function toast(message) {
    $("#toastMessage").textContent = message;

    bootstrap.Toast.getOrCreateInstance(
        $("#appToast"),
        { delay: 3500 }
    ).show();
}

function notice(message, error = false) {
    const n = $("#notice");

    n.textContent = message;
    n.classList.toggle("error", error);
    n.classList.remove("d-none");

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}

function clearNotice() {
    $("#notice").classList.add("d-none");
}


// =====================================================
// COOKIE AND CSRF TOKEN MANAGEMENT
// =====================================================

function readCookie(name) {
    return document.cookie
        .split("; ")
        .find(x => x.startsWith(name + "="))
        ?.split("=")
        .slice(1)
        .join("=");
}

async function csrf() {
    const response = await fetch("/api/auth/csrf", {
        credentials: "same-origin"
    });

    if (response.ok) {
        const data = await response.json();

        state.csrf = data.token ||
            decodeURIComponent(
                readCookie("XSRF-TOKEN") || ""
            );
    }

    return state.csrf;
}


// =====================================================
// CENTRAL API REQUEST FUNCTION
// =====================================================

async function api(url, options = {}) {
    const method = (options.method || "GET").toUpperCase();

    const headers = {
        ...(options.headers || {})
    };

    if (
        options.body &&
        typeof options.body !== "string"
    ) {
        headers["Content-Type"] = "application/json";

        options = {
            ...options,
            body: JSON.stringify(options.body)
        };
    }

    if (!["GET", "HEAD", "OPTIONS"].includes(method)) {
        const token = state.csrf || await csrf();

        if (token) {
            headers["X-XSRF-TOKEN"] = token;
        }
    }

    const response = await fetch(url, {
        ...options,
        method,
        headers,
        credentials: "same-origin"
    });

    if (response.status === 204) {
        return null;
    }

    const type = response.headers.get("content-type") || "";

    const data = type.includes("application/json")
        ? await response.json()
        : await response.text();

    if (!response.ok) {
        throw new Error(
            data?.message ||
            data ||
            "The request could not be completed"
        );
    }

    return data;
}


// =====================================================
// AUTHENTICATION PANEL SWITCHING
// =====================================================

function switchAuth(panel) {
    $("#loginPanel").classList.toggle(
        "d-none",
        panel !== "login"
    );

    $("#registerPanel").classList.toggle(
        "d-none",
        panel !== "register"
    );

    $$(".auth-tab").forEach(button => {
        button.classList.toggle(
            "active",
            button.dataset.auth === panel
        );
    });
}

$$("[data-auth]").forEach(button => {
    button.addEventListener("click", () => {
        switchAuth(button.dataset.auth);
    });
});

$$("[data-switch]").forEach(button => {
    button.addEventListener("click", () => {
        switchAuth(button.dataset.switch);
    });
});


// =====================================================
// LOGIN
// =====================================================

$("#loginForm").addEventListener("submit", async e => {
    e.preventDefault();

    const form = e.currentTarget;
    const f = new FormData(form);

    try {
        await csrf();

        await api("/api/auth/login", {
            method: "POST",
            body: {
                email: f.get("email"),
                password: f.get("password")
            }
        });

        await loadCurrentUser();

    } catch (err) {
        toast(err.message);
    }
});


// =====================================================
// CITIZEN REGISTRATION
// =====================================================

$("#registerForm").addEventListener("submit", async e => {
    e.preventDefault();

    const form = e.currentTarget;
    const f = new FormData(form);

    if (f.get("password") !== f.get("confirmPassword")) {
        toast("Passwords do not match");
        return;
    }

    try {
        await csrf();

        await api("/api/auth/register", {
            method: "POST",
            body: Object.fromEntries(f.entries())
        });

        toast("Your account has been created. Sign in to continue.");

        form.reset();
        switchAuth("login");

    } catch (err) {
        toast(err.message);
    }
});


// =====================================================
// LOAD CURRENT USER
// =====================================================

async function loadCurrentUser() {
    try {
        state.user = await api("/api/auth/me");
        showApp();

    } catch {
        state.user = null;

        appView.classList.add("d-none");
        authView.classList.remove("d-none");
    }
}


// =====================================================
// DISPLAY DASHBOARD BASED ON USER ROLE
// =====================================================

function showApp() {
    clearNotice();

    authView.classList.add("d-none");
    appView.classList.remove("d-none");

    $("#userIdentity").textContent =
        state.user.fullName + " · " +
        state.user.role.replace("_", " ");

    [
        "citizenDashboard",
        "staffDashboard",
        "adminDashboard"
    ].forEach(id => {
        $("#" + id).classList.add("d-none");
    });

    if (state.user.role === "CITIZEN") {
        $("#citizenDashboard").classList.remove("d-none");

        $("#citizenName").textContent =
            state.user.fullName.split(" ")[0];

        loadCitizen();

    } else if (state.user.role === "STAFF") {
        $("#staffDashboard").classList.remove("d-none");

        loadStaff();

    } else if (state.user.role === "ADMIN") {
        $("#adminDashboard").classList.remove("d-none");

        loadAdmin();

    } else {
        notice("Your account role is not recognized.", true);
    }
}


// =====================================================
// LOGOUT
// =====================================================

$("#logoutBtn").addEventListener("click", async () => {
    try {
        await api("/api/auth/logout", {
            method: "POST"
        });

    } catch (err) {
        console.error("Logout error:", err);
    }

    state.user = null;
    state.csrf = null;

    appView.classList.add("d-none");
    authView.classList.remove("d-none");

    switchAuth("login");
});


// =====================================================
// COMMON TABLE AND PAGINATION FUNCTIONS
// =====================================================

function emptyRow(cols, text) {
    return `
        <tr>
            <td colspan="${cols}">
                <div class="empty-state">${text}</div>
            </td>
        </tr>
    `;
}

function renderPager(id, data, onPage) {
    const el = $("#" + id);

    if (!el) return;

    const total = Math.max(1, data.totalPages || 0);
    const page = data.page || 0;

    el.innerHTML = `
        <span>
            Page ${page + 1} of ${total}
            · ${data.totalElements || 0} records
        </span>

        <div>
            <button
                class="btn-small btn-secondary"
                data-page="${page - 1}"
                ${page <= 0 ? "disabled" : ""}
            >
                Previous
            </button>

            <button
                class="btn-small btn-secondary"
                data-page="${page + 1}"
                ${page + 1 >= total ? "disabled" : ""}
            >
                Next
            </button>
        </div>
    `;

    el.querySelectorAll("[data-page]").forEach(button => {
        button.addEventListener("click", () => {
            if (!button.disabled) {
                onPage(Number(button.dataset.page));
            }
        });
    });
}

let officeTimeZone = "Asia/Karachi";

function officeDate() {
    return new Intl.DateTimeFormat("en-CA", {
        timeZone: officeTimeZone,
        year: "numeric",
        month: "2-digit",
        day: "2-digit"
    }).format(new Date());
}

function statusBadge(status) {
    return `
        <span class="status ${status}">
            ${status.replace("_", " ")}
        </span>
    `;
}

function escapeHtml(value) {
    return String(value ?? "").replace(
        /[&<>"']/g,
        character => ({
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#39;"
        })[character]
    );
}


// =====================================================
// CITIZEN DASHBOARD
// =====================================================

async function loadCitizen() {
    try {
        const [services, bookings] = await Promise.all([
            api("/api/services"),

            api(
                "/api/citizen/bookings?page=" +
                state.citizenPage +
                "&size=10"
            )
        ]);

        state.services = services;
        state.bookings = bookings.content;

        state.citizenCounts = {
            upcoming: bookings.upcomingCount || 0,
            completed: bookings.completedCount || 0
        };

        renderCitizen();

        renderPager(
            "citizenPagination",
            bookings,
            next => {
                state.citizenPage = next;
                loadCitizen();
            }
        );

    } catch (err) {
        notice(err.message, true);
    }
}

function renderCitizen() {
    const upcoming = state.citizenCounts.upcoming;
    const completed = state.citizenCounts.completed;

    $("#citizenStats").innerHTML = [
        ["" + upcoming, "Upcoming appointments"],
        ["" + completed, "Completed visits"],
        ["" + state.services.length, "Services available"]
    ].map(item => `
        <div class="stat-card">
            <div class="stat-value">${item[0]}</div>
            <div class="stat-label">${item[1]}</div>
        </div>
    `).join("");

    $("#serviceCards").innerHTML = state.services.length
        ? state.services.map(service => `
            <article class="service-card">
                <h3>${escapeHtml(service.name)}</h3>

                <p>${escapeHtml(service.description)}</p>

                <div class="service-meta">
                    ◷ ${service.durationMinutes} minutes
                </div>

                <button
                    class="btn-primary"
                    data-book="${service.id}"
                >
                    Book appointment →
                </button>
            </article>
        `).join("")
        : `
            <div class="empty-state">
                No services are currently available.
            </div>
        `;

    $("#citizenBookings").innerHTML = state.bookings.length
        ? state.bookings.map(booking => `
            <tr>
                <td>
                    <span class="reference">
                        ${escapeHtml(booking.referenceNumber)}
                    </span>
                </td>

                <td>${escapeHtml(booking.service)}</td>
                <td>${booking.date}</td>
                <td>${booking.time}</td>
                <td>${statusBadge(booking.status)}</td>

                <td>
                    <button
                        class="btn-small btn-secondary"
                        data-print="${booking.id}"
                    >
                        Print
                    </button>

                    ${
            booking.status === "BOOKED" &&
            booking.date > officeDate()
                ? `
                                <button
                                    class="btn-small btn-red"
                                    data-cancel="${booking.id}"
                                >
                                    Cancel
                                </button>
                            `
                : ""
        }
                </td>
            </tr>
        `).join("")
        : emptyRow(6, "Your appointments will appear here.");
}


// =====================================================
// PRINT APPOINTMENT CONFIRMATION
// =====================================================

function printAppointment(id) {
    const appointment = state.bookings.find(
        item => item.id === Number(id)
    );

    if (!appointment) {
        toast("Appointment is not available on this page");
        return;
    }

    const printWindow = window.open(
        "",
        "_blank",
        "width=760,height=800"
    );

    if (!printWindow) {
        toast("Allow pop-ups to print your confirmation");
        return;
    }

    printWindow.document.open();

    printWindow.document.write(`
        <!doctype html>
        <html>
        <head>
            <meta charset="utf-8">
            <title>Appointment Confirmation</title>

            <style>
                body {
                    font-family: Arial, sans-serif;
                    color: #172033;
                    margin: 48px;
                    line-height: 1.5;
                }

                .sheet {
                    max-width: 650px;
                    margin: auto;
                    border: 1px solid #d7deea;
                    padding: 36px;
                }

                .eyebrow {
                    text-transform: uppercase;
                    letter-spacing: 2px;
                    color: #64748b;
                    font-size: 12px;
                }

                h1 {
                    margin: 8px 0 28px;
                    font-size: 28px;
                }

                .ref {
                    font-size: 22px;
                    font-weight: 700;
                    letter-spacing: 1px;
                    padding: 14px;
                    background: #f1f5f9;
                }

                .row {
                    padding: 14px 0;
                    border-bottom: 1px solid #e2e8f0;
                }

                .label {
                    color: #64748b;
                    font-size: 12px;
                    text-transform: uppercase;
                }

                .value {
                    font-weight: 600;
                }

                .note {
                    margin-top: 28px;
                    color: #475569;
                    font-size: 13px;
                }

                @media print {
                    body {
                        margin: 0;
                    }

                    .sheet {
                        border: 0;
                    }
                }
            </style>
        </head>

        <body>
            <main class="sheet">
                <div class="eyebrow">
                    Government Office · Appointment Confirmation
                </div>

                <h1>Appointment details</h1>

                <div class="ref">
                    ${escapeHtml(appointment.referenceNumber)}
                </div>

                <div class="row">
                    <div class="label">Service</div>
                    <div class="value">
                        ${escapeHtml(appointment.service)}
                    </div>
                </div>

                <div class="row">
                    <div class="label">Appointment date</div>
                    <div class="value">
                        ${escapeHtml(appointment.date)}
                    </div>
                </div>

                <div class="row">
                    <div class="label">Appointment time</div>
                    <div class="value">
                        ${escapeHtml(appointment.time)}
                    </div>
                </div>

                <div class="row">
                    <div class="label">Status</div>
                    <div class="value">
                        ${escapeHtml(appointment.status.replace("_", " "))}
                    </div>
                </div>

                <p class="note">
                    Please arrive before your scheduled appointment time
                    and keep this reference number available.
                    If this appointment is cancelled, this confirmation
                    is no longer valid for service.
                </p>
            </main>

            <script>
                window.onload = () => window.print();
            <\/script>
        </body>
        </html>
    `);

    printWindow.document.close();
}


// =====================================================
// CITIZEN SERVICE BOOKING
// =====================================================

$("#serviceCards").addEventListener("click", e => {
    const button = e.target.closest("[data-book]");

    if (button) {
        openBooking(Number(button.dataset.book));
    }
});

$("#citizenBookings").addEventListener("click", async e => {
    const printButton = e.target.closest("[data-print]");

    if (printButton) {
        printAppointment(printButton.dataset.print);
        return;
    }

    const button = e.target.closest("[data-cancel]");

    if (!button) return;

    if (!confirm("Cancel this appointment?")) return;

    try {
        await api(
            "/api/citizen/bookings/" +
            button.dataset.cancel +
            "/cancel",
            { method: "POST" }
        );

        toast("Appointment cancelled");
        loadCitizen();

    } catch (err) {
        toast(err.message);
    }
});

$("#refreshCitizen").addEventListener("click", loadCitizen);


// =====================================================
// LOAD AVAILABLE APPOINTMENT SLOTS
// =====================================================

async function openBooking(id) {
    const service = state.services.find(
        item => item.id === id
    );

    if (!service) return;

    state.selectedService = service;

    $("#bookingServiceName").textContent = service.name;
    $("#bookingServiceDescription").textContent = service.description;

    $("#slotChoices").innerHTML = `
        <div class="empty-state">
            Loading available times…
        </div>
    `;

    bootstrap.Modal.getOrCreateInstance(
        $("#bookingModal")
    ).show();

    try {
        const slots = await api(
            "/api/services/" + id + "/slots"
        );

        $("#slotChoices").innerHTML = slots.length
            ? slots.map(slot => `
                <div class="slot-option">
                    <div>
                        <strong>
                            ${slot.date} · ${slot.startTime}
                        </strong>

                        <span>
                            ${slot.available} places available
                        </span>
                    </div>

                    <button
                        class="btn-primary"
                        data-slot="${slot.id}"
                    >
                        Select
                    </button>
                </div>
            `).join("")
            : `
                <div class="empty-state">
                    No appointment times are currently available.
                </div>
            `;

    } catch (err) {
        $("#slotChoices").innerHTML = `
            <div class="empty-state">
                ${escapeHtml(err.message)}
            </div>
        `;
    }
}


// =====================================================
// BOOK APPOINTMENT
// =====================================================

$("#slotChoices").addEventListener("click", async e => {
    const button = e.target.closest("[data-slot]");

    if (!button) return;

    button.disabled = true;

    try {
        const result = await api(
            "/api/citizen/bookings",
            {
                method: "POST",
                body: {
                    slotId: Number(button.dataset.slot)
                }
            }
        );

        bootstrap.Modal.getInstance(
            $("#bookingModal")
        ).hide();

        toast(
            "Appointment booked · " +
            result.referenceNumber
        );

        loadCitizen();

    } catch (err) {
        toast(err.message);
        button.disabled = false;
    }
});


// =====================================================
// STAFF DASHBOARD
// =====================================================

async function loadStaff(
    search = "",
    status = "",
    page = state.staffPage
) {
    try {
        state.staffPage = page;

        const query = new URLSearchParams({
            page: String(page),
            size: "10"
        });

        if (search) query.set("search", search);
        if (status) query.set("status", status);

        const result = await api(
            "/api/staff/appointments?" + query.toString()
        );

        renderStaff(result.content);

        renderPager(
            "staffPagination",
            result,
            next => loadStaff(search, status, next)
        );

        $("#todayLabel").textContent =
            new Date().toLocaleDateString(undefined, {
                day: "numeric",
                month: "short",
                year: "numeric"
            });

    } catch (err) {
        notice(err.message, true);
    }
}

function renderStaff(rows) {
    const counts = [
        "BOOKED",
        "ARRIVED",
        "IN_SERVICE"
    ].map(status => {
        return rows.filter(
            appointment => appointment.status === status
        ).length;
    });

    $("#staffStats").innerHTML = [
        ["" + rows.length, "Appointments today"],
        ["" + (counts[1] + counts[0]), "Arrived / waiting"],
        ["" + counts[2], "Currently in service"]
    ].map(item => `
        <div class="stat-card">
            <div class="stat-value">${item[0]}</div>
            <div class="stat-label">${item[1]}</div>
        </div>
    `).join("");

    $("#staffQueue").innerHTML = rows.length
        ? rows.map(appointment => `
            <tr>
                <td>
                    <span class="reference">
                        ${escapeHtml(appointment.referenceNumber)}
                    </span>
                </td>

                <td>${escapeHtml(appointment.citizen)}</td>
                <td>${escapeHtml(appointment.service)}</td>
                <td>${appointment.time}</td>
                <td>${statusBadge(appointment.status)}</td>
                <td>${staffActions(appointment)}</td>
            </tr>
        `).join("")
        : emptyRow(6, "No appointments match this queue.");
}

function staffActions(appointment) {
    if (appointment.status === "BOOKED") {
        return `
            <button
                class="btn-small btn-green"
                data-status="ARRIVED"
                data-id="${appointment.id}"
            >
                Mark arrived
            </button>
        `;
    }

    if (appointment.status === "ARRIVED") {
        return `
            <button
                class="btn-small btn-amber"
                data-status="IN_SERVICE"
                data-id="${appointment.id}"
            >
                In service
            </button>
        `;
    }

    if (appointment.status === "IN_SERVICE") {
        return `
            <button
                class="btn-small btn-green"
                data-status="COMPLETED"
                data-id="${appointment.id}"
            >
                Complete
            </button>
        `;
    }

    return "—";
}


// =====================================================
// UPDATE APPOINTMENT STATUS
// =====================================================

$("#staffQueue").addEventListener("click", async e => {
    const button = e.target.closest("[data-status]");

    if (!button) return;

    button.disabled = true;

    try {
        await api(
            "/api/staff/appointments/" +
            button.dataset.id +
            "/status",
            {
                method: "POST",
                body: {
                    status: button.dataset.status
                }
            }
        );

        toast("Appointment status updated");

        loadStaff(
            $("#staffQuery").value,
            $("#staffStatus").value,
            0
        );

    } catch (err) {
        toast(err.message);
        button.disabled = false;
    }
});

$("#staffSearch").addEventListener("submit", e => {
    e.preventDefault();

    loadStaff(
        $("#staffQuery").value,
        $("#staffStatus").value,
        0
    );
});

$("#refreshStaff").addEventListener("click", () => {
    loadStaff(
        $("#staffQuery").value,
        $("#staffStatus").value,
        0
    );
});


// =====================================================
// ADMIN DASHBOARD
// =====================================================

async function loadAdmin() {
    try {
        const data = await api("/api/admin/overview");

        $("#adminStats").innerHTML = [
            ["" + data.activeServices, "Active services"],
            ["" + data.slotsToday, "Slots today"],
            ["" + data.bookingsToday, "Bookings today"],
            ["" + data.staffAccounts, "Staff accounts"]
        ].map(item => `
            <div class="stat-card">
                <div class="stat-value">${item[0]}</div>
                <div class="stat-label">${item[1]}</div>
            </div>
        `).join("");

        await Promise.all([
            loadAdminServices(),
            loadAdminSlots(),
            loadAdminStaff()
        ]);

    } catch (err) {
        notice(err.message, true);
    }
}


// =====================================================
// ADMIN TABS
// =====================================================

function adminTab(name) {
    $$(".admin-tab").forEach(button => {
        button.classList.toggle(
            "active",
            button.dataset.admin === name
        );
    });

    [
        "services",
        "slots",
        "staff",
        "summary"
    ].forEach(tab => {
        $("#admin" + tab[0].toUpperCase() + tab.slice(1))
            .classList.toggle("d-none", tab !== name);
    });
}

$$(".admin-tab").forEach(button => {
    button.addEventListener("click", () => {
        adminTab(button.dataset.admin);
    });
});

$("#refreshAdmin").addEventListener("click", loadAdmin);


// =====================================================
// ADMIN SERVICE MANAGEMENT
// =====================================================

async function loadAdminServices() {
    const rows = await api("/api/admin/services");

    state.adminServices = rows;

    $("#adminServiceRows").innerHTML = rows.length
        ? rows.map(service => `
            <tr>
                <td>
                    <strong>${escapeHtml(service.name)}</strong>
                </td>

                <td>${escapeHtml(service.description)}</td>
                <td>${service.durationMinutes} min</td>

                <td>
                    ${
            service.active
                ? '<span class="status COMPLETED">Active</span>'
                : '<span class="status CANCELLED">Inactive</span>'
        }
                </td>

                <td>
                    <button
                        class="btn-small btn-amber"
                        data-edit-service="${service.id}"
                    >
                        Edit
                    </button>

                    ${
            service.active
                ? `
                                <button
                                    class="btn-small btn-red"
                                    data-deactivate-service="${service.id}"
                                >
                                    Deactivate
                                </button>
                            `
                : ""
        }
                </td>
            </tr>
        `).join("")
        : emptyRow(5, "No services have been created.");

    $("#slotService").innerHTML = rows
        .filter(service => service.active)
        .map(service => `
            <option value="${service.id}">
                ${escapeHtml(service.name)}
            </option>
        `).join("");
}


// =====================================================
// CREATE OR UPDATE SERVICE
// FIXED: STORE FORM BEFORE AWAIT
// =====================================================

$("#serviceForm").addEventListener("submit", async e => {
    e.preventDefault();

    const form = e.currentTarget;

    const f = new FormData(form);
    const id = f.get("id");

    const body = {
        name: f.get("name"),
        description: f.get("description"),
        durationMinutes: Number(f.get("durationMinutes"))
    };

    try {
        await api(
            id
                ? "/api/admin/services/" + id
                : "/api/admin/services",
            {
                method: id ? "PUT" : "POST",
                body
            }
        );

        form.reset();

        form.elements.id.value = "";
        form.elements.durationMinutes.value = 20;

        toast("Service saved");

        await loadAdmin();

    } catch (err) {
        toast(err.message);
    }
});


// =====================================================
// EDIT OR DEACTIVATE SERVICE
// =====================================================

$("#adminServiceRows").addEventListener("click", async e => {
    const edit = e.target.closest("[data-edit-service]");

    const deactivate = e.target.closest(
        "[data-deactivate-service]"
    );

    if (edit) {
        const service = state.adminServices.find(
            item => item.id === Number(edit.dataset.editService)
        );

        if (!service) return;

        const form = $("#serviceForm");

        form.elements.id.value = service.id;
        form.elements.name.value = service.name;
        form.elements.description.value = service.description;
        form.elements.durationMinutes.value =
            service.durationMinutes;

        form.scrollIntoView({
            behavior: "smooth"
        });
    }

    if (
        deactivate &&
        confirm("Deactivate this service?")
    ) {
        try {
            await api(
                "/api/admin/services/" +
                deactivate.dataset.deactivateService +
                "/deactivate",
                { method: "PATCH" }
            );

            toast("Service deactivated");

            await loadAdmin();

        } catch (err) {
            toast(err.message);
        }
    }
});


// =====================================================
// ADMIN APPOINTMENT SLOT MANAGEMENT
// =====================================================

async function loadAdminSlots(page = state.adminSlotPage) {
    state.adminSlotPage = page;

    const result = await api(
        "/api/admin/slots?page=" + page + "&size=10"
    );

    const rows = result.content;

    renderPager(
        "adminSlotPagination",
        result,
        next => loadAdminSlots(next)
    );

    $("#adminSlotRows").innerHTML = rows.length
        ? rows.map(slot => `
            <tr>
                <td>${escapeHtml(slot.service.name)}</td>
                <td>${slot.appointmentDate}</td>

                <td>
                    ${slot.startTime}–${slot.endTime}
                </td>

                <td>${slot.capacity}</td>
                <td>—</td>

                <td>
                    <button
                        class="btn-small btn-red"
                        data-delete-slot="${slot.id}"
                    >
                        Delete
                    </button>
                </td>
            </tr>
        `).join("")
        : emptyRow(6, "No appointment slots have been created.");
}


// =====================================================
// CREATE APPOINTMENT SLOT
// FIXED: STORE FORM BEFORE AWAIT
// =====================================================

$("#slotForm").addEventListener("submit", async e => {
    e.preventDefault();

    const form = e.currentTarget;
    const f = new FormData(form);

    const body = {
        serviceId: Number(f.get("serviceId")),
        appointmentDate: f.get("appointmentDate"),
        startTime: f.get("startTime"),
        endTime: f.get("endTime"),
        capacity: Number(f.get("capacity"))
    };

    try {
        await api("/api/admin/slots", {
            method: "POST",
            body
        });

        form.reset();

        toast("Appointment slot created");

        await loadAdminSlots();

    } catch (err) {
        toast(err.message);
    }
});


// =====================================================
// DELETE APPOINTMENT SLOT
// =====================================================

$("#adminSlotRows").addEventListener("click", async e => {
    const button = e.target.closest("[data-delete-slot]");

    if (!button) return;

    if (!confirm("Delete this appointment slot?")) return;

    try {
        await api(
            "/api/admin/slots/" + button.dataset.deleteSlot,
            { method: "DELETE" }
        );

        toast("Slot deleted");

        await loadAdminSlots();

    } catch (err) {
        toast(err.message);
    }
});


// =====================================================
// ADMIN STAFF ACCOUNT MANAGEMENT
// =====================================================

async function loadAdminStaff(page = state.adminStaffPage) {
    state.adminStaffPage = page;

    const result = await api(
        "/api/admin/staff?page=" + page + "&size=10"
    );

    const rows = result.content;

    renderPager(
        "adminStaffPagination",
        result,
        next => loadAdminStaff(next)
    );

    $("#adminStaffRows").innerHTML = rows.length
        ? rows.map(staff => `
            <tr>
                <td>${escapeHtml(staff.fullName)}</td>
                <td>${escapeHtml(staff.email)}</td>
                <td>${escapeHtml(staff.phone)}</td>

                <td>
                    ${
            staff.active
                ? '<span class="status COMPLETED">Active</span>'
                : '<span class="status CANCELLED">Inactive</span>'
        }
                </td>

                <td>
                    <button
                        class="btn-small ${staff.active ? "btn-red" : "btn-green"}"
                        data-staff-id="${staff.id}"
                        data-active="${!staff.active}"
                    >
                        ${staff.active ? "Deactivate" : "Activate"}
                    </button>
                </td>
            </tr>
        `).join("")
        : emptyRow(5, "No staff accounts have been created.");
}


// =====================================================
// CREATE STAFF ACCOUNT
// FIXED: STORE FORM BEFORE AWAIT
// =====================================================

$("#staffForm").addEventListener("submit", async e => {
    e.preventDefault();

    const form = e.currentTarget;
    const f = new FormData(form);

    try {
        await api("/api/admin/staff", {
            method: "POST",
            body: Object.fromEntries(f.entries())
        });

        form.reset();

        toast("Staff account created");

        await loadAdminStaff();

    } catch (err) {
        toast(err.message);
    }
});


// =====================================================
// ACTIVATE OR DEACTIVATE STAFF ACCOUNT
// =====================================================

$("#adminStaffRows").addEventListener("click", async e => {
    const button = e.target.closest("[data-staff-id]");

    if (!button) return;

    try {
        await api(
            "/api/admin/staff/" +
            button.dataset.staffId +
            "/active",
            {
                method: "PATCH",
                body: {
                    active: button.dataset.active === "true"
                }
            }
        );

        toast("Staff account updated");

        await loadAdminStaff();

    } catch (err) {
        toast(err.message);
    }
});


// =====================================================
// ADMIN APPOINTMENT SUMMARY
// =====================================================

$("#summaryForm").addEventListener("submit", async e => {
    e.preventDefault();

    try {
        const data = await api(
            "/api/admin/summary?" +
            new URLSearchParams({
                from: $("#summaryFrom").value,
                to: $("#summaryTo").value
            })
        );

        const keys = [
            "BOOKED",
            "ARRIVED",
            "IN_SERVICE",
            "COMPLETED",
            "CANCELLED"
        ];

        $("#summaryResults").innerHTML = keys.map(key => `
            <div class="summary-item">
                <strong>${data[key] || 0}</strong>
                <span>${key.replace("_", " ")}</span>
            </div>
        `).join("");

    } catch (err) {
        toast(err.message);
    }
});


// =====================================================
// EXPORT APPOINTMENT SUMMARY
// =====================================================

$("#exportSummary").addEventListener("click", () => {
    const from = $("#summaryFrom").value;
    const to = $("#summaryTo").value;

    if (!from || !to) {
        toast("Select both dates before exporting");
        return;
    }

    window.location.href =
        "/api/admin/summary/export?" +
        new URLSearchParams({ from, to });
});


// =====================================================
// APPLICATION INITIALIZATION
// =====================================================

(async function initializeApplication() {
    try {
        const officeConfigResponse = await fetch("/api/config/office", {
            credentials: "same-origin"
        });
        if (officeConfigResponse.ok) {
            const officeConfig = await officeConfigResponse.json();
            if (officeConfig.timeZone) {
                officeTimeZone = officeConfig.timeZone;
            }
        }

        await csrf();
        await loadCurrentUser();

    } catch (err) {
        console.error(
            "Application initialization error:",
            err
        );

        authView.classList.remove("d-none");
        appView.classList.add("d-none");
    }
})();
