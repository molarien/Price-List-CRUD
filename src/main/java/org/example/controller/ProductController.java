package org.example.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.example.model.Product;
import org.example.service.PdfService;
import org.example.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Controller
public class ProductController {

    private final ProductService productService;
    private final PdfService pdfService;

    public ProductController(ProductService productService, PdfService pdfService) {
        this.productService = productService;
        this.pdfService = pdfService;
    }

    @GetMapping("/")
    public String viewHomePage(@RequestParam(value = "keyword", required = false) String keyword, Model model) {

        List<Product> filteredProducts = productService.searchProducts(keyword);

        model.addAttribute("products", filteredProducts);
        model.addAttribute("newProduct", new Product());
        model.addAttribute("keyword", keyword);
        return "index";
    }

    @PostMapping("/addProduct")
    public String addProduct(@ModelAttribute("newProduct") Product product){
        productService.saveProduct(product);
        return "redirect:/";
    }


    @PostMapping("/updateProduct")
    public String updateProduct(@ModelAttribute("product") Product product) {

        productService.saveProduct(product);
        return "redirect:/";
    }


    @GetMapping("/deleteProduct/{id}")
    public String deleteProduct(@PathVariable("id") int id) {
        productService.deleteProduct(id);
        return "redirect:/";
    }

    @GetMapping("/downloadPdf")
    public void downloadPriceList(HttpServletResponse response) throws IOException{
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=es_emin_baharat_fiyat_listesi.pdf");

        List<Product> products = productService.getAllProduct();
        pdfService.exportToA4Pdf(response, products);
    }
}