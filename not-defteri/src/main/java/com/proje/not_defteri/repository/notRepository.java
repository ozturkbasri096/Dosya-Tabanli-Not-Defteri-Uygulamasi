package com.proje.not_defteri.repository;

import com.proje.not_defteri.model.not;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class notRepository {
    private final Path dosyaYolu = Paths.get("notlar.csv");

    public void kaydet(not yeniNot) throws IOException {
        String temizBaslik = yeniNot.getBaslik().replace(";", ",");
        String temizIcerik = yeniNot.getIcerik().replace(";", ",");
        String satir = temizBaslik + ";" + temizIcerik + System.lineSeparator();

        Files.writeString(dosyaYolu, satir, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public List<not> tumunuGetir() throws IOException {
        List<not> notListesi = new ArrayList<>();
        if (!Files.exists(dosyaYolu)) {
            return notListesi;
        }

        List<String> satirlar = Files.readAllLines(dosyaYolu);
        for (String satir : satirlar) {
            String[] parcalar = satir.split(";", 2);
            if (parcalar.length == 2) {
                notListesi.add(new not(parcalar[0], parcalar[1]));
            }
        }
        return notListesi;
    }
}