package pk.edu.sibau.governmentappointment.controller;
import pk.edu.sibau.governmentappointment.model.*;import pk.edu.sibau.governmentappointment.repository.*;import pk.edu.sibau.governmentappointment.service.BookingService;import jakarta.validation.Valid;import jakarta.validation.constraints.NotNull;import jakarta.validation.constraints.Positive;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.*;import org.springframework.data.domain.*;
@RestController @RequestMapping("/api/citizen")
public class CitizenController {
private final UserRepository users;private final AppointmentRepository appointments;private final BookingService booking;
public CitizenController(UserRepository users,AppointmentRepository appointments,BookingService booking){this.users=users;this.appointments=appointments;this.booking=booking;}
private User current(Authentication a){return users.findByEmailIgnoreCase(a.getName()).orElseThrow();}
@GetMapping("/bookings") public Map<String,Object> bookings(Authentication auth,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size){if(page<0||size<1)throw new IllegalArgumentException("Page must be zero or greater and size must be positive");Page<Appointment> result=appointments.findByCitizenIdOrderByAppointmentDateDescAppointmentTimeDesc(current(auth).getId(),PageRequest.of(page,Math.min(size,100)));return pageView(result.map(this::view));}
private Map<String,Object> pageView(Page<?> page){return Map.of("content",page.getContent(),"page",page.getNumber(),"size",page.getSize(),"totalElements",page.getTotalElements(),"totalPages",page.getTotalPages());}
@PostMapping("/bookings") public Map<String,Object> book(@Valid @RequestBody BookingRequest body,Authentication auth){return view(booking.book(body.slotId(),current(auth)));}
@PostMapping("/bookings/{id}/cancel") public Map<String,String> cancel(@PathVariable Long id,Authentication auth){booking.cancel(id,current(auth));return Map.of("message","Appointment cancelled");}
private Map<String,Object> view(Appointment a){return Map.of("id",a.getId(),"referenceNumber",a.getReferenceNumber(),"service",a.getSlot().getService().getName(),"date",a.getAppointmentDate(),"time",a.getAppointmentTime(),"status",a.getStatus().name());}
private record BookingRequest(@NotNull @Positive Long slotId) {}
}
