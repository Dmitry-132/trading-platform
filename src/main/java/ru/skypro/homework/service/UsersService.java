package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.NewPassword;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;

/**
 * Сервис для работы с пользователями.
 * <p> Реализуется в классе {@link ru.skypro.homework.service.impl.UsersServiceImpl}
 */
public interface UsersService {

    /**
     * Возвращает данные текущего авторизованного пользователя.
     * @return DTO {@link ru.skypro.homework.dto.User} с информацией о пользователе
     * @throws org.springframework.web.server.ResponseStatusException с кодом 401,
     *         если пользователь не авторизован или не найден в базе данных
     */
    User getUser();

    /**
     * Обновляет информацию о пользователе, используя педанные в dto данные, после чего возвращает это dto.
     * @return DTO с информацией о пользователе
     * @throws org.springframework.web.server.ResponseStatusException с кодом 401,
     *         если пользователь не авторизован или не найден в базе данных
     */
    UpdateUser updateUser(UpdateUser updateUser);

    /**
     * Обновляет аватарку пользователя на передаваемый файл.
     * @throws org.springframework.web.server.ResponseStatusException с кодом 401,
     *         если пользователь не авторизован или не найден в базе данных, а также если была провалена проверка загружаемого файла
     */
    void updateUserImage(MultipartFile image);

    /**
     * Обновляет пароль пользователеля.
     * @param newPassword DTO, содержащий текущий и новый пароль
     * @throws org.springframework.web.server.ResponseStatusException с кодом 401,
     *         если пользователь не авторизован или не найден в базе данных, или с кодом 403,
     *         если указан неверный текущий пароль
     */
    void setPassword(NewPassword newPassword);
}
