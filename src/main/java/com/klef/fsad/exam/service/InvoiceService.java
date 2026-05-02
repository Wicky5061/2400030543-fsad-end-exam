package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    public String addInvoice(Invoice invoice) {
        if (invoice.getInvoiceId() == null) {
            return "Error: Invoice ID must not be null";
        }
        invoiceRepository.save(invoice);
        return "Invoice Added Successfully with ID: " + invoice.getInvoiceId();
    }

    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public Optional<Invoice> getInvoiceById(Long id) {
        return invoiceRepository.findById(id);
    }
}
