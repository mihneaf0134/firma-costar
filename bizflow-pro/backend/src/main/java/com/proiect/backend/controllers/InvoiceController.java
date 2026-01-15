package com.proiect.backend.controllers;

import com.proiect.backend.model.Invoice;
import com.proiect.backend.repositories.InvoiceRepository;
import com.proiect.backend.services.FinancialService.InvoiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin(origins = "http://localhost:4200")
public class InvoiceController {
    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_CONTABIL', 'ROLE_DIRECTOR')")
    @GetMapping
    public ResponseEntity<List<Invoice>> getAllInvoices(Principal principal) {
        return ResponseEntity.ok(invoiceService.getInvoicesByUsername(principal.getName()));
    }

    @PreAuthorize("hasAuthority('ROLE_CONTABIL')")
    @PostMapping
    public ResponseEntity<Invoice> createInvoice(@RequestBody Invoice invoice, Principal principal) {
        return ResponseEntity.ok(invoiceService.save(invoice,principal.getName()));
    }

    @PreAuthorize("hasAuthority('ROLE_CONTABIL')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteInvoice(@PathVariable Integer id,Principal principal) {
        invoiceService.deleteById(id, principal.getName());
        return ResponseEntity.noContent().build();
    }
    @PreAuthorize("hasAuthority('ROLE_CONTABIL')")
    @PutMapping("/{id}")
    public ResponseEntity<Invoice> updateInvoice(@PathVariable Integer id, @RequestBody Invoice invoice, Principal principal) {
        return ResponseEntity.ok(invoiceService.update(id, invoice, principal.getName()));
    }
}
