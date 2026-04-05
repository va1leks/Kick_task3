package by.egor.kick_task3;

import com.sun.tools.javac.Main;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import by.egor.kick_task3.entity.Car;
import by.egor.kick_task3.parser.ConfigurationParser;
import by.egor.kick_task3.reader.ConfigurationReader;
import by.egor.kick_task3.service.ParkingLot;
import by.egor.kick_task3.exception.ParkingException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@SpringBootApplication
public class KickTask3Application {

  private static final Logger logger = LogManager.getLogger(KickTask3Application.class);

  public static void main(String[] args) {

      String fileName = "data/input.txt"; // Убедись, что файл лежит в корне проекта

      ConfigurationReader reader = new ConfigurationReader();
      ConfigurationParser parser = new ConfigurationParser();

      try {
        // 1. Читаем строки из файла
        List<String> lines = reader.readLines(fileName);

        // 2. Парсим данные
        // (Так как методы в твоем парсере private, я предполагаю наличие публичного метода
        // или вызываю их напрямую, если ты сменишь модификатор на public)
        int capacity = Integer.parseInt(lines.get(0).trim());
        int carCount = Integer.parseInt(lines.get(1).trim());

        // 3. Инициализируем синглтон ParkingLot (как мы обсуждали через init)
        ParkingLot.setCapacity(capacity);
        ParkingLot parkingLot = ParkingLot.getInstance();

        logger.info("Конфигурация загружена. Мест: {}, Машин: {}", capacity, carCount);

        // 4. Создаем пул потоков для машин
        ExecutorService executor = Executors.newFixedThreadPool(carCount);
        List<Callable<Boolean>> carTasks = new ArrayList<>();

        for (int i = 1; i <= carCount; i++) {
          carTasks.add(new Car(i, parkingLot));
        }

        // 5. Запускаем все машины и ждем завершения (invokeAll использует Callable)
        logger.info("Машины начинают движение к парковке...");
        List<Future<Boolean>> results = executor.invokeAll(carTasks);

        // Завершаем работу пула
        executor.shutdown();
        logger.info("Работа парковки завершена. Все машины обслужены.");

      } catch (ParkingException e) {
        logger.error("Критическая ошибка приложения: " + e.getMessage());
      } catch (InterruptedException e) {
        logger.error("Работа потоков была прервана", e);
        Thread.currentThread().interrupt();
      } catch (Exception e) {
        logger.error("Непредвиденная ошибка: ", e);
      }
    }
  }
