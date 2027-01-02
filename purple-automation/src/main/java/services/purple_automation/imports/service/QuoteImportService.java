package services.purple_automation.imports.service;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import services.purple_automation.entities.customer.Customer;
import services.purple_automation.entities.quotes.Quote;
import services.purple_automation.repositories.CustomerRepository;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@Service
public class QuoteImportService extends AbstractImportService {

  private final String QUOTE_REFERENCE = "quoteReference";
  private final String QUOTE_DATE = "quoteDate";
  private final String EXPIRATION_DATE = "expirationDate";
  private final String CUSTOMER_REFERENCE = "customerReference";
  private final String DELIVERY_ADDRESS_LINE_1 = "deliveryAddressLine1";
  private final String DELIVERY_ADDRESS_LINE_2 = "deliveryAddressLine2";
  private final String DELIVERY_ADDRESS_LINE_3 = "deliveryAddressLine3";
  private final String DELIVERY_CITY = "deliveryCity";
  private final String DELIVERY_COUNTRY = "deliveryCountry";
  private final String VAT_RATE = "vatRate";
  private final String TOTAL_EXCL_VAT = "totalExclVat";

  private final Set<String> requiredFields = Set.of(QUOTE_REFERENCE, QUOTE_DATE, CUSTOMER_REFERENCE, VAT_RATE, TOTAL_EXCL_VAT);

  private final CustomerRepository customerRepository;

  public QuoteImportService(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  @Override
  public void processFile(MultipartFile file) throws IOException {
    super.processFile(file);

    InputStream stream = file.getInputStream();
    Reader reader = new InputStreamReader(stream);

    CSVFormat csvFormat = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).build();

    Set<String> suppliedHeaders = new HashSet<>(csvFormat.parse(reader).getHeaderNames());
    Set<String> missingHeaders = requiredFields.stream().filter(fld -> !suppliedHeaders.contains(fld)).collect(Collectors.toSet());

    if (!missingHeaders.isEmpty()) {
      throw new IllegalArgumentException(String.format("Missing header/s please provide: %s", missingHeaders.stream().collect(Collectors.joining(", "))));
    }

    Iterable<CSVRecord> rows = csvFormat.parse(reader);

    for (CSVRecord row : rows) {
      Quote quote = new Quote();
      String customerRef = row.get("customerReference");
      if (customerRef == null || customerRef.isEmpty())
        throw new IllegalArgumentException(String.format("Failed to import row %s - no customer reference provided", String.valueOf(row.getRecordNumber())));

      Customer customer = customerRepository.findCustomerByReference(customerRef).orElse(null);


      for (String header : suppliedHeaders) {
        quote.setFromField(header, row.get(header));
      }
    }

  }

}
