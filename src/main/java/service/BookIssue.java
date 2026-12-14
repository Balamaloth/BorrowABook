package service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import com.infy.exception.InfyAcademyException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BookIssue {

	private static final Logger LOGGER = LogManager.getLogger(BookIssue.class);

	public void bookDetails(String bookName) throws InfyAcademyException {
		try {
			Properties properties = loadProperties();
			String successMessage;
			String bookValue;

			if (properties.getProperty("B1_NAME").equals(bookName)) {
				bookValue = properties.getProperty("B1_VALUE");
			} else if (properties.getProperty("B2_NAME").equals(bookName)) {
				bookValue = properties.getProperty("B2_VALUE");
			} else {
				throw new InfyAcademyException(properties.getProperty("INVALID_BOOKNAME"));
			}

			if (Integer.parseInt(bookValue) > 0) {
				successMessage = properties.getProperty("BOOK_AVAILABLE") + " " + bookName;
				System.out.println(successMessage);
				LOGGER.info(successMessage);
			} else {
				throw new InfyAcademyException(properties.getProperty("BOOK_UNAVAILABLE"));
			}
		} catch (InfyAcademyException exception) {
			LOGGER.error(exception.getMessage(), exception);
			throw exception;
		}
	}

	private Properties loadProperties() throws InfyAcademyException {
		Properties properties = new Properties();
		try (InputStream input = BookIssue.class.getClassLoader()
				.getResourceAsStream("configuration.properties")) {
			if (input == null) {
				throw new IOException("configuration.properties was not found");
			}
			properties.load(input);
		} catch (IOException exception) {
			LOGGER.error("Unable to load configuration.properties", exception);
			throw new InfyAcademyException("Unable to load configuration.properties");
		}
		return properties;
	}
}
