package ru.skypro.homework.service;

import ru.skypro.homework.dto.Register;

/**
 * Сервис для аутентификации и регистрации пользователей.
 * <p>Реализуется в классе {@link ru.skypro.homework.service.impl.AuthServiceImpl}
 */
public interface AuthService {

    /**
     * Проверяет корректность учетных данных пользователя. <p> При использовании HttpBasic аутентификация происходит
     * на уровне фильтров Spring Security, этот метод используется для дополнительной логики или совместимости.
     * @param userName логин (email) пользователя
     * @param password пароль в незашифрованном виде
     * @return true, если пользователь существует и пароль совпадает с хэшем в БД, иначе false
     */
    boolean login(String userName, String password);
    /**
     * Регистрирует нового пользователя в системе.
     * @param register DTO с данными для регистрации
     * @return true, если  email не занят и регистрация прошла успешно, иначе false
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code 400}, если данные не прошли валидацию
     */
    boolean register(Register register);
}
