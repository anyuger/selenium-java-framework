package com.anton.qa.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads simple CSV test data files from the test resources folder.
 */
public final class CsvReader
{
    private CsvReader()
    {
    }

    /**
     * Reads a CSV file from the classpath and returns its data rows.
     * The first line is treated as a header and skipped. Only the last
     * column may contain commas.
     *
     * @param path    resource path, e.g. "testdata/invalid_logins.csv"
     * @param columns number of columns in each row
     *
     * @return one Object[] per data row, ready for a TestNG DataProvider
     *
     * @throws IllegalArgumentException if the file is not found or a row has
     *                                  a different number of columns than expected
     * @throws UncheckedIOException     if the file cannot be read
     */
    public static Object[][] readRows(final String path, final int columns)
    {
        InputStream in = CsvReader.class.getClassLoader().getResourceAsStream(path);
        if (in == null)
        {
            throw new IllegalArgumentException("Test data file not found: " + path);
        }

        List<Object[]> rows = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)))
        {
            reader.readLine(); // skip header
            String line;
            while ((line = reader.readLine()) != null)
            {
                if (!line.isBlank())
                {
                    String[] fields = line.split(",", columns);
                    if (fields.length != columns)
                    {
                        throw new IllegalArgumentException(
                                "Expected " + columns + " columns but found " +
                                fields.length + " in " + path + ": " + line);
                    }

                    for (int i = 0; i < fields.length; i++)
                    {
                        fields[i] = unquote(fields[i]);
                    }
                    rows.add(fields);
                }
            }
        }
        catch (IOException e)
        {
            throw new UncheckedIOException("Cannot read test data file: " + path, e);
        }
        return rows.toArray(new Object[0][]);
    }

    /*
     * Removes surrounding double quotes that spreadsheet tools add
     * around fields containing commas, e.g. "a, b" -> a, b
     */
    private static String unquote(final String value)
    {
        if (value.length() >= 2 && value.startsWith("\"") && value.endsWith("\""))
        {
            return value.substring(1, value.length() - 1);
        }
        return value;
    }
}
