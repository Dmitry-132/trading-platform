package ru.skypro.homework.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Сервис для работы с изображениями.
 * <p> Используется в следующих классах: <p> {@link ru.skypro.homework.service.impl.UsersServiceImpl} метод {@code updateUserImage}
 * <p> {@link ru.skypro.homework.service.impl.AdsServiceImpl} методы {@code addAd}; {@code updateImage}
 */
@Slf4j
@Service
public class ImageService {

    @Value("${app.upload.dir}")
    private String uploadDir;

    /**
     * Валидирует, сохраняет новое изображение и удаляет старое (в случае наличия).
     * @param image        загружаемый файл (MultipartFile)
     * @param oldImagePath путь к старому изображению (возможен null)
     * @return относительный URL-путь к новому изображению ("/images/UUID.jpg")
     * @throws ResponseStatusException если файл пустой, превышает лимиты, имеет неверный формат или не прошел проверку сигнатуры
     */
    @Transactional
    public String updateImage(MultipartFile image, String oldImagePath) {

        if (image == null || image.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Файл изображения не может быть пустым");
        }

        long maxSizeBytes = 10 * 1024 * 1024;
        if (image.getSize() > maxSizeBytes) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Размер файла превышает 10 Мб. ( " + (image.getSize() / 1024 / 1024) + " Мб )");
        }
        //стандарт безопасности (Defense in Depth)
        // Проверка MIME-типа (ContentType)
        String contentType = image.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Разрешены только файлы изображений");
        }

        // Проверка расширения файла
        String originalFilename = image.getOriginalFilename();
        if (originalFilename == null || !originalFilename.toLowerCase().matches(".*\\.(jpg|jpeg|png|gif|webp)$")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Неподдерживаемый формат файла. Разрешены: jpg, jpeg, png, gif, webp");
        }
//        позже разобраться, как добавить проверку сигнатуры, сверкой первых 8 байт файла
//        JPEG начинается с FF D8 FF / PNG начинается с 89 50 4E 47
//        ещё можно глянуть про контроль пропорций (вроде можно использовать Java ImageIO, но надо смотреть по поддерживаемым форматам, с ними тоже покопаться
//        webp в базовом ImageIO не читается, для него imageio-webp )

        String extension = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
        String uniqueFilename = UUID.randomUUID().toString() + extension;

        try {

            Path path = Paths.get(uploadDir, uniqueFilename);

            Files.createDirectories(path.getParent()); // по необходимости создает все необходимые директории в пути

            if (oldImagePath != null && !oldImagePath.isBlank()) {
                try {
                    String filename = oldImagePath.substring(oldImagePath.lastIndexOf("/") + 1);

                    Path filePath = Paths.get(uploadDir, filename).toAbsolutePath().normalize();

                    if (Files.deleteIfExists(filePath)) {
                        log.info("Старое изображение успешно удалено: {}", filename);
                    }
                } catch (Exception e) {
                    log.error("Не удалось удалить старое изображение: {}", oldImagePath, e);
                }
            }

            image.transferTo(path.toFile()); // Переносит файл из временного хранилища Spring в папку
            log.info("Изображение сохранено");

        } catch (Exception e) {
            log.error("Ошибка при сохранении изображения");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Не удалось сохранить изображение");
        }
        return "/images/" + uniqueFilename;
    }

}
