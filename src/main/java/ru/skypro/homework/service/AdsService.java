package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;

/**
 * Сервис для управления объявлениями.
 * <p>Реализуется в классе {@link ru.skypro.homework.service.impl.AdsServiceImpl}
 */
public interface AdsService {

    /**
     * Возвращает полную информацию об объявлении, включая данные автора.
     * @return DTO {@link ExtendedAd} с полной информацией
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code 401}, если пользователь не авторизован, или {@code 404}, если объявление не найдено
     */
    ExtendedAd getAds(Integer id);

    /**
     * Возвращает список объявлений, созданных текущим авторизованным пользователем.
     * @return DTO {@link Ads} со списком объявлений пользователя
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code 401}, если пользователь не авторизован
     */
    Ads getAdsMe();

    /**
     * Возвращает список всех объявлений.
     * @return DTO {@link Ads}, содержащий общее количество и список кратких сведений об объявлениях
     */
    Ads getAllAds();

    /**
     * Создает новое объявление с загрузкой изображения.
     * @param properties DTO с данными объявления
     * @param image файл изображения для объявления
     * @return DTO {@link Ad} созданного объявления
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code 401}, если пользователь не авторизован, или {@code 400} при ошибке загрузки файла
     */
    Ad addAd(CreateOrUpdateAd properties, MultipartFile image);

    /**
     * Обновляет данные существующего объявления. <p> Доступно только автору объявления или администратору.
     * @param id идентификатор объявления
     * @param properties DTO с новыми данными
     * @return DTO {@link Ad} обновленного объявления
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code 401}, если пользователь не авторизован, {@code 403},
     * если у пользователя нет прав на редактирование, или {@code 404}, если объявление не найдено
     */
    Ad updateAds(Integer id, CreateOrUpdateAd properties);

    /**
     * Обновляет изображение объявления. <p> Старое изображение удаляется. Доступно только автору объявления или администратору.
     * @param id идентификатор объявления
     * @param image новый файл изображения
     * @return массив байтов загруженного изображения
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code 401}, если пользователь не авторизован, {@code 403},
     * если у пользователя нет прав на редактирование, или {@code 404}, если объявление не найдено, или {@code 500}, если файл не удалось прочесть
     */
    byte[] updateImage(Integer id, MultipartFile image);

    /**
     * Удаляет объявление по ID. <p> Доступно только автору объявления или администратору.
     * @param id идентификатор объявления
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code 401}, если пользователь не авторизован,
     * с кодом {@code 403}, если у пользователя нет прав на редактирование, или {@code 404}, если объявление не найдено
     */
    void removeAd(Integer id);
}
