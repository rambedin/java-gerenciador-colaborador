package br.com.sistema.api.adapter.out.file.xlsx.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.stereotype.Component;

import lombok.extern.log4j.Log4j2;

/**
 * Serviço para geração de planilhas XLSX a partir de listas/sets de objetos.
 * <p>
 * Observação: ajuste o import da annotation {@code IXLSXColumn} para o pacote
 * correto do seu projeto, caso ela não esteja neste mesmo package.
 */
@Log4j2
@Component
public class ExcelGeneratorAdapterOutXLSXService {

    /**
     * Gera um arquivo XLSX em memória contendo os dados da lista informada.
     *
     * @param <T>  tipo de cada item da lista
     * @param list lista de objetos a exportar
     * @param uuid identificador para logs
     * @return stream com o conteúdo do arquivo XLSX
     */
    public <T> ByteArrayInputStream listToExcel(final List<T> list, final String uuid)
            throws IllegalAccessException, InvocationTargetException, IOException {

        SXSSFWorkbook workbook = new SXSSFWorkbook(2000);
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        log.info("iniciando geração do arquivo excel. uuid={}", uuid);
        Sheet sheet = workbook.createSheet("PAG. 1");

        int index = 0;
        if (list != null && !list.isEmpty()) {
            int inicio = Instant.now().getNano();
            index = fillWorkSheet(list, sheet, index);
            workbook.write(out);
            int duracao = Instant.now().getNano() - inicio;
            log.info("excel gerado com {} registros. demorou {}ns. uuid={}", list.size(), duracao, uuid);
        } else {
            // ainda escreve cabeçalho se conseguir inferir a classe
            log.info("lista vazia. criando apenas cabeçalho (se possível). uuid={}", uuid);
        }

        // Opcional: forçar descarte de linhas temporárias do SXSSF
        workbook.dispose();
        workbook.close();

        return new ByteArrayInputStream(out.toByteArray());
    }

    /**
     * Preenche a planilha com base em uma {@link List}.
     */
    public <T> int fillWorkSheet(final List<T> list, final Sheet sheet, int index)
            throws IllegalAccessException, InvocationTargetException {

        for (T object : list) {
            if (index == 0) {
                createHeader(object.getClass(), sheet);
                index++;
            }

            Row linha = sheet.createRow(index);
            for (Method method : object.getClass().getDeclaredMethods()) {
                if (method.isAnnotationPresent(IXLSXColumn.class)) {
                    int colIndex = method.getAnnotation(IXLSXColumn.class).index();
                    Cell cell = linha.createCell(colIndex);
                    Object response = method.invoke(object);

                    if (response != null) {
                        if (response instanceof BigDecimal) {
                            cell.setCellValue(String.valueOf(response).replace(".", ","));
                        } else if (response instanceof LocalDate) {
                            LocalDate localDate = (LocalDate) response;
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                            String formattedDate = localDate.format(formatter);
                            cell.setCellValue(formattedDate);
                        } else {
                            cell.setCellValue(String.valueOf(response));
                        }
                    }
                }
            }
            index++;
        }
        return index;
    }

    /**
     * Preenche a planilha com base em um {@link Set}.
     */
    public <T> int fillWorkSheet(final Set<T> list, final Sheet sheet, int index)
            throws IllegalAccessException, InvocationTargetException {

        for (T object : list) {
            if (index == 0) {
                createHeader(object.getClass(), sheet);
                index++;
            }

            Row linha = sheet.createRow(index);
            for (Method method : object.getClass().getDeclaredMethods()) {
                if (method.isAnnotationPresent(IXLSXColumn.class)) {
                    int colIndex = method.getAnnotation(IXLSXColumn.class).index();
                    Cell cell = linha.createCell(colIndex);
                    Object response = method.invoke(object);

                    if (response != null) {
                        if (response instanceof BigDecimal) {
                            cell.setCellValue(String.valueOf(response).replace(".", ","));
                        } else if (response instanceof LocalDate) {
                            LocalDate localDate = (LocalDate) response;
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                            String formattedDate = localDate.format(formatter);
                            cell.setCellValue(formattedDate);
                        } else {
                            cell.setCellValue(String.valueOf(response));
                        }
                    }
                }
            }
            index++;
        }
        return index;
    }

    /**
     * Cria o cabeçalho lendo a annotation {@code IXLSXColumn} dos métodos da classe.
     */
    private <T> void createHeader(final Class<T> clazz, final Sheet sheet) {
        Row rowHeader = sheet.createRow(0);

        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(IXLSXColumn.class)) {
                int colIndex = method.getAnnotation(IXLSXColumn.class).index();
                String name = method.getAnnotation(IXLSXColumn.class).name();
                Cell cell = rowHeader.createCell(colIndex);
                cell.setCellValue(name);
            }
        }
    }
}
