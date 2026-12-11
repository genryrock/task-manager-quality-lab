package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Преобразует текстовое значение параметра priority в перечисление {@link TaskPriority}.
 * Некорректное значение не подменяется на NORMAL, а приводит к InvalidTaskPriorityException
 * с сохранением исходной причины.
 */
@Component
public class TaskPriorityParser {

    /**
     * Разбирает приоритет без учёта регистра и пробелов по краям.
     *
     * @param rawValue текстовое значение из запроса; null означает отсутствие фильтра
     * @return приоритет или null, если параметр не передан
     * @throws InvalidTaskPriorityException если значение не соответствует LOW, NORMAL или HIGH
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
