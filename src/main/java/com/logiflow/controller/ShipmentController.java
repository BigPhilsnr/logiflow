package com.logiflow.controller;

import com.logiflow.model.Shipment;
import com.logiflow.model.ShipmentStatus;
import com.logiflow.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/shipments")
@PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
public class ShipmentController {

    @Autowired
    private ShipmentRepository shipmentRepository;

    @GetMapping
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Shipment> getShipmentById(@PathVariable Long id) {
        return shipmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Shipment createShipment(@Valid @RequestBody Shipment shipment) {
        return shipmentRepository.save(shipment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Shipment> updateShipment(@PathVariable Long id, @Valid @RequestBody Shipment shipmentDetails) {
        return shipmentRepository.findById(id)
                .map(shipment -> {
                    shipment.setShipmentDate(shipmentDetails.getShipmentDate());
                    shipment.setDeliveryDate(shipmentDetails.getDeliveryDate());
                    shipment.setStatus(shipmentDetails.getStatus());
                    shipment.setTrackingNumber(shipmentDetails.getTrackingNumber());
                    shipment.setCarrier(shipmentDetails.getCarrier());
                    shipment.setSalesOrder(shipmentDetails.getSalesOrder());
                    return ResponseEntity.ok(shipmentRepository.save(shipment));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShipment(@PathVariable Long id) {
        if (shipmentRepository.existsById(id)) {
            shipmentRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/status/{status}")
    public List<Shipment> getShipmentsByStatus(@PathVariable ShipmentStatus status) {
        return shipmentRepository.findByStatus(status);
    }

    @GetMapping("/tracking/{trackingNumber}")
    public ResponseEntity<Shipment> getShipmentByTrackingNumber(@PathVariable String trackingNumber) {
        return shipmentRepository.findByTrackingNumber(trackingNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}