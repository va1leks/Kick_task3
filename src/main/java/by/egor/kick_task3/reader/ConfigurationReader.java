package by.egor.kick_task3.reader;

import by.egor.kick_task3.exception.ParkingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class ConfigurationReader {

  Logger logger = LoggerFactory.getLogger(ConfigurationReader.class);

  public List<String> readLines(String fileName) throws ParkingException {
    try {
      List<String> lines = Files.readAllLines(Paths.get(fileName));
      logger.info("Файл конфигурации прочитан: " + fileName + " (" + lines.size() + " строк)");
      return lines;
    } catch (IOException e) {
      logger.error("Ошибка чтения файла: " + fileName);
      throw new ParkingException("Не удалось прочитать " + fileName, e);
    }
  }

}
