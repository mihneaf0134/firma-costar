package com.proiect.backend.services.FinancialService;

import com.proiect.backend.model.Invoice;
import com.proiect.backend.model.User;
import com.proiect.backend.repositories.InvoiceRepository;
import com.proiect.backend.repositories.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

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

    public Invoice save(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }

    public void deleteById(Integer id) {
        invoiceRepository.deleteById(id);
    }
}

