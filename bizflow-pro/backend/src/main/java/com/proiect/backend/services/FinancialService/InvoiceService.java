package com.proiect.backend.services.FinancialService;

import com.proiect.backend.model.Invoice;
import com.proiect.backend.model.User;
import com.proiect.backend.repositories.InvoiceRepository;
import com.proiect.backend.repositories.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final UserRepository userRepository;

    public InvoiceService(InvoiceRepository invoiceRepository, UserRepository userRepository) {
        this.invoiceRepository = invoiceRepository;
        this.userRepository = userRepository;
    }

    public List<Invoice> getInvoicesByUsername(String username){
        User user = userRepository.findByUsernameOrEmail(username,username);
        return invoiceRepository.findByCompanyId(user.getCompany().getId());
    }

    public Invoice save(Invoice invoice,String username) {
        User user = userRepository.findByUsernameOrEmail(username,username);
        if(user != null && user.getCompany() != null){
            invoice.setCompany(user.getCompany());
        }else {
            throw new RuntimeException("Utilizatorul nu are asociata nicio firma");
        }
        return invoiceRepository.save(invoice);
    }

    public void deleteById(Integer id, String username) {
        Optional<Invoice> optionalInvoice = invoiceRepository.findById(id);
        Invoice invoice;
        if (optionalInvoice.isPresent()) {
            invoice = optionalInvoice.get();
        } else {
            throw new RuntimeException("Factura nu a fost gasita");
        }

        User user = userRepository.findByUsernameOrEmail(username, username);
        if (invoice.getCompany().getId().equals(user.getCompany().getId())) {
            invoiceRepository.delete(invoice);
        } else {
            throw new RuntimeException("Nu se poate sterge aceasta factura");
        }
    }

    public Invoice update(Integer id, Invoice invoiceDetails, String username) {
        Optional<Invoice> optionalInvoice = invoiceRepository.findById(id);
        Invoice invoice;
        if (optionalInvoice.isPresent()) {
            invoice = optionalInvoice.get();
        } else {
            throw new RuntimeException("Factura nu a fost gasita");
        }

        User user = userRepository.findByUsernameOrEmail(username, username);
        if (!invoice.getCompany().getId().equals(user.getCompany().getId())) {
            throw new RuntimeException("Nu se poate modifica aceasta factura");
        }

        invoice.setInvoiceNumber(invoiceDetails.getInvoiceNumber());
        invoice.setIssueDate(invoiceDetails.getIssueDate());
        invoice.setAmount(invoiceDetails.getAmount());
        invoice.setStatus(invoiceDetails.getStatus());

        return invoiceRepository.save(invoice);
    }
}

