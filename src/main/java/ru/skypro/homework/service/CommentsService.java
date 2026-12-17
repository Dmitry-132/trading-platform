package ru.skypro.homework.service;

import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;

/**
 * Сервис для управления комментариями к объявлениям.
 * <p> Реализуется в классе {@link ru.skypro.homework.service.impl.CommentsServiceImpl}
 */
public interface CommentsService {

    /**
     * Возвращает список всех комментариев к указанному объявлению.
     * @param id идентификатор объявления
     * @return DTO {@link Comments} со списком комментариев, отсортированных по дате создания
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code  401} или {@code  404}
     */
    Comments getComments(Integer id);

    /**
     * Добавляет новый комментарий к объявлению от имени текущего пользователя.
     *
     * @param id идентификатор объявления
     * @param dto DTO с текстом комментария
     * @return DTO {@link Comment} созданного комментария
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code  401} или {@code  404}
     */
    Comment addComment(Integer id, CreateOrUpdateComment dto);

    /**
     * Обновляет текст существующего комментария. <p> Доступно только автору комментария или администратору.
     * @param adId идентификатор объявления
     * @param commentId идентификатор комментария
     * @param dto DTO с новым текстом комментария
     * @return DTO {@link Comment} обновленного комментария
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code  401}, {@code  403} или {@code  404}
     */
    Comment updateComment(Integer adId, Integer commentId, CreateOrUpdateComment dto);

    /**
     * Удаляет комментарий по ID. <p> Доступно только автору комментария или администратору.
     * @param adId идентификатор объявления
     * @param commentId идентификатор комментария
     * @throws org.springframework.web.server.ResponseStatusException с кодом {@code  401}, {@code  403} или {@code  404}
     */
    void deleteComment(Integer adId, Integer commentId);
}