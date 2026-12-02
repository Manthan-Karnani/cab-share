package com.campuscab.controller;

import static com.campuscab.controller.AuthController.id;

import com.campuscab.dto.Decision;
import com.campuscab.dto.JoinRequest;
import com.campuscab.dto.NewRide;
import com.campuscab.dto.Notice;
import com.campuscab.dto.Profile;
import com.campuscab.dto.Ride;
import com.campuscab.dto.Student;
import com.campuscab.service.Store;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.security.Principal;
import java.time.Instant;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class RideController {

  final Store store;

  public RideController(Store store) {
    this.store = store;
  }

  @PutMapping("/api/me")
  Student profile(Principal p, @Valid @RequestBody Profile body) {
    return store.profile(id(p), body.name(), body.blockNumber());
  }

  @GetMapping("/api/rides")
  List<Ride> search(
    Principal p,
    @RequestParam Instant flightAt,
    @RequestParam @NotBlank @Size(max = 100) String destination,
    @RequestParam(defaultValue = Store.CAMPUS) @NotBlank @Size(
      max = 100
    ) String origin
  ) {
    return store.search(id(p), flightAt, destination, origin);
  }

  @GetMapping("/api/rides/suggestions")
  List<Ride> suggestions(Principal p) {
    return store.suggestions(id(p));
  }

  @PostMapping("/api/rides")
  Ride create(Principal p, @Valid @RequestBody NewRide r) {
    return store.create(
      id(p),
      r.destination(),
      r.flightAt(),
      r.pickupAt(),
      r.capacity(),
      r.notes(),
      r.origin()
    );
  }

  @GetMapping("/api/rides/mine")
  List<Ride> mine(Principal p) {
    return store.mine(id(p));
  }

  @PostMapping("/api/rides/{rideId}/requests")
  JoinRequest join(Principal p, @PathVariable long rideId) {
    return store.request(rideId, id(p));
  }

  @GetMapping("/api/requests")
  List<JoinRequest> requests(Principal p) {
    return store.requests(id(p));
  }

  @PutMapping("/api/requests/{requestId}")
  Map<?, ?> decide(
    Principal p,
    @PathVariable long requestId,
    @Valid @RequestBody Decision body
  ) {
    store.decide(requestId, id(p), body.accept());
    return Map.of(
      "message",
      body.accept() ? "Request accepted." : "Request declined."
    );
  }

  @DeleteMapping("/api/rides/{rideId}")
  Map<?, ?> cancel(Principal p, @PathVariable long rideId) {
    store.cancel(rideId, id(p));
    return Map.of("message", "Ride cancelled.");
  }

  @GetMapping("/api/notifications")
  List<Notice> notices(Principal p) {
    return store.notices(id(p));
  }

  @PutMapping("/api/notifications/read")
  Map<?, ?> read(Principal p) {
    store.readNotices(id(p));
    return Map.of("message", "Notifications read.");
  }
}
