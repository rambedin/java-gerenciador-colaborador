package br.com.sistema.api.adapter.out.file.xlsx;

import br.com.sistema.api.adapter.out.file.xlsx.service.ExcelGeneratorAdapterOutXLSXService;
import br.com.sistema.api.adapter.out.s3.FileAdapterOutS3Service;
import br.com.sistema.api.application.port.outbound.ExportaColaborador;
import br.com.sistema.api.domain.models.colaborador.ColaboradorDomain;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Log4j2
@Service
public class ColaboradorAdapterOutFileService extends FileAdapterOutS3Service implements ExportaColaborador {

    @Autowired
    private ExcelGeneratorAdapterOutXLSXService generatorAdapterOutXLSXService;

    @Override
    public void paraCSV(File file, List<ColaboradorDomain> data) throws IOException {



    }
}
