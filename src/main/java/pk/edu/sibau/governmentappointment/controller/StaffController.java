package pk.edu.sibau.governmentappointment.controller;
import pk.edu.sibau.governmentappointment.model.*;import pk.edu.sibau.governmentappointment.repository.*;import pk.edu.sibau.governmentappointment.service.BookingService;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.time.LocalDate;import java.time.Clock;import java.util.*;
@RestController @RequestMapping("/api/staff")
public class StaffController {
private final UserRepository users;private final AppointmentRepository appointments;private final BookingService booking;private final Clock clock;
public StaffController(UserRepository users,AppointmentRepository appointments,BookingService booking,Clock clock){this.users=users;this.appointments=appointments;this.booking=booking;this.clock=clock;}
private User current(Authentication a){return users.findByEmailIgnoreCase(a.getName()).orElseThrow();}
@GetMapping("/appointments") public List<Map<String,Object>> queue(@RequestParam(required=false) String search,@RequestParam(required=false) AppointmentStatus status){return appointments.searchQueue(LocalDate.now(clock),search==null||search.isBlank()?null:search.trim(),status).stream().map(this::view).toList();}
@GetMapping("/search") public List<Map<String,Object>> search(@RequestParam String q,@RequestParam(required=false) AppointmentStatus status){return appointments.searchQueue(LocalDate.now(clock),q.trim(),status).stream().map(this::view).toList();}
@PostMapping("/appointments/{id}/status") public Map<String,Object> status(@PathVariable Long id,@RequestBody Map<String,String> body,Authentication auth){return view(booking.changeStatus(id,AppointmentStatus.valueOf(body.get("status")),current(auth)));}
private Map<String,Object> view(Appointment a){return Map.of("id",a.getId(),"referenceNumber",a.getReferenceNumber(),"citizen",a.getCitizen().getFullName(),"service",a.getSlot().getService().getName(),"date",a.getAppointmentDate(),"time",a.getAppointmentTime(),"status",a.getStatus().name());}
}