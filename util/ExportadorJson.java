package com.cog.atletas.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.OutputStream;
import java.util.List;

public class ExportadorJson {
    private final ObjectMapper mapper = new ObjectMapper();

    public void escribirLista(OutputStream out, List<?> lista) throws Exception {
        mapper.writeValue(out, lista);
    }
}