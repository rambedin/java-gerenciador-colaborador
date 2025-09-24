package br.com.sistema.api.application.port.outbound;

import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;

import java.io.File;
import java.io.IOException;
import java.util.List;

public interface ExportaColaborador {
    void paraCSV(File file, List<ColaboradorDomain> data) throws IOException;
}
