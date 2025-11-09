package com.cog.atletas.util;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import java.io.Writer;
import java.util.List;

public class ExportadorCsv {
    public void escribirFilas(Writer writer, List<String[]> filas) throws Exception {
        try (CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT.withHeader())) {
            for (String[] f : filas) {
                printer.printRecord((Object[]) f);
            }
        }
    }
}