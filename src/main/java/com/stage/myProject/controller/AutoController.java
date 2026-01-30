package com.stage.myProject.controller;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.stage.myProject.entity.Auto;
import com.stage.myProject.service.AutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/auto")
public class AutoController {

    @Autowired
    private AutoService autoService;

    @PostMapping("/create")
    public ResponseEntity<?> createAuto(@Valid @RequestBody Auto auto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return new ResponseEntity<>(bindingResult.getAllErrors(), HttpStatus.BAD_REQUEST);
        }

        if(auto == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Body mancante");


        Auto nuovaAuto = autoService.addAuto(auto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuovaAuto);
    }

    @GetMapping("/read/{id}")
    public ResponseEntity<?> getAutoById(@PathVariable("id") long id) {
        Auto auto = autoService.getAutoById(id);

        if (auto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID non presente");
        }
        return ResponseEntity.ok(auto);
    }

    @GetMapping("/readAll")
    public ResponseEntity<?> readAllAuto() {
        List<Auto> listaAuto = autoService.readAllAuto();
        return listaAuto.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.status(HttpStatus.OK).body(listaAuto);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAuto(@PathVariable("id") long id, @Valid @RequestBody Auto auto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return new ResponseEntity<>(bindingResult.getAllErrors(), HttpStatus.BAD_REQUEST);
        }
        Auto autoAggiornata = autoService.updateAuto(id, auto);

        return ResponseEntity.ok(autoAggiornata);
    }


    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generaPdfAuto() {
        try {
            List<Auto> listaAuto = autoService.readAllAuto(); // Assicurati che il metodo si chiami così nel service

            if (listaAuto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT)
                        .header("X-Message", "Nessun auto presente")
                        .build();
            }

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            ByteArrayOutputStream output = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, output);

            document.open();
            document.add(new Paragraph("Lista Parco Auto: "));
            document.add(new Paragraph(" ")); // riga vuota

            for (Auto a : listaAuto) {
                String immatricolazioneStr = (a.getDataImmatricolazione() != null) ? a.getDataImmatricolazione().format(dtf) : "N/A";
                String inserimentoStr = (a.getDataInserimento() != null) ? a.getDataInserimento().format(dtf) : "N/A";

                document.add(new Paragraph(
                        "- ID: " + a.getIdAuto() +
                                ", Targa: " + a.getTarga() +
                                ", Marca: " + a.getMarca() +
                                ", Modello: " + a.getModello() +
                                ", Immatricolazione: " + immatricolazioneStr +
                                ", Inserimento: " + inserimentoStr
                ));
                document.add(new Paragraph(" "));
            }

            document.close();

            byte[] pdfBytes = output.toByteArray();

            HttpHeaders headers = new HttpHeaders();
            headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=parco_auto.pdf");
            headers.setContentType(MediaType.APPLICATION_PDF);

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @GetMapping("/test-insert")
    public ResponseEntity<?> testInsert() {
        Auto a = new Auto();
        a.setTarga("TEST002");
        a.setMarca("Porsche");
        a.setModello("Carrera 3");
        a.setDataImmatricolazione(java.time.LocalDate.now());

        Auto salvata = autoService.addAuto(a);

        if (salvata == null) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Errore durante l'inserimento");
        }

        return ResponseEntity.ok("Auto inserita con successo! ID: " + salvata.getIdAuto());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteAuto(@PathVariable("id") long id) {

        Auto autoEsistente = autoService.getAutoById(id);

        if (autoEsistente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID non presente");
        }

        autoService.deleteAuto(id);
        return ResponseEntity.ok("Auto con ID " + id + " eliminata con successo");
    }
}
