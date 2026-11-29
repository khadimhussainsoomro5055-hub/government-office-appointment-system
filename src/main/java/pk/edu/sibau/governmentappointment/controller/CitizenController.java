package pk.edu.sibau.governmentappointment.controller;
import pk.edu.sibau.governmentappointment.model.*;import pk.edu.sibau.governmentappointment.repository.*;import pk.edu.sibau.governmentappointment.service.BookingService;import jakarta.validation.Valid;import jakarta.validation.constraints.NotNull;import jakarta.validation.constraints.Positive;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/citizen")
public class CitizenController {
private final UserRepository users;private final AppointmentRepository appointments;private final BookingService booking;
public CitizenController(UserRepository users,AppointmentRepository appointments,BookingService booking){this.users=users;this.appointments=appointments;this.booking=booking;}
private User current(Authentication a){return users.findByEmailIgnoreCase(a.getName()).orElseThrow();}
@GetMapping("/bookings") public List<Map<String,Object>> bookings(Authentication auth){return appointments.findByCitizenIdOrderByAppointmentDateDescAppointmentTimeDesc(current(auth).getId()).stream().map(this::view).toList();}
@PostMapping("/bookings") public Map<String,Object> book(@Valid @RequestBody BookingRequest body,Authentication auth){return view(booking.book(body.slotId(),current(auth)));}
@PostMapping("/bookings/{id}/cancel") public Map<String,String> cancel(@PathVariable Long id,Authentication auth){booking.cancel(id,current(auth));return Map.of("message","Appointment cancelled");}
private Map<String,Object> view(Appointment a){return Map.of("id",a.getId(),"referenceNumber",a.getReferenceNumber(),"service",a.getSlot().getService().getName(),"date",a.getAppointmentDate(),"time",a.getAppointmentTime(),"status",a.getStatus().name());}
private record BookingRequest(@NotNull @Positive Long slotId) {}
}
