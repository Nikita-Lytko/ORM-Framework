# Проект

Учебная платформа для онлайн курса.

# Стек

- **Java 21**.
- **Spring Boot 3.5.7**.
  - Spring Web.
  - Spring Data JPA.
  - Validation.
  - Testcontainers.
  - Lombok.
- **PostgreSQL 16**. 
- **Maven**. 

# Предварительные условия

- Java 21.
- Docker и Docker Compose.
- WSL2/Ubuntu.


## Запуск проекта

### 1. Запустить PostgreSQL

```bash
docker compose up -d
```

### 2. Запустить приложение

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```


## Запуск тестов

```bash
./mvnw -DskipTests=false test
```


### Курсы и контент

**Создание курса:**
```bash
curl -X POST http://localhost:8080/api/courses \
  -H "Content-Type: application/json" \
  -d '{
  "title": "Основы Java",
  "description": "Курс для начинающих",
  "categoryId": 1,
  "teacherId": 1,
  "tagIds": [1, 2]
}'

# Ответ: 201 Created
# {
#   "id": 2,
#   "title": "Основы Java",
#   "description": "Курс для начинающих",
#   "duration": null,
#   "startDate": null,
#   "categoryName": "Программирование",
#   "teacherName": "Иван Петров",
#   "tagNames": ["Java", "ORM"]
# }
```

**Получение курса:**
```bash
curl http://localhost:8080/api/courses/1

# Ответ: 200 OK
# {
#    "id":1,
#    "title": "Основы Hibernate и JPA",
#    "description":"Изучение объектно-реляционного отображения в Java",
#    "duration":"8 недель",
#    "startDate":"2025-11-12",
#    "categoryName":"Программирование",
#    "teacherName":"Иван Петров",
#    "tagNames":["Java","ORM"]
# }
```

**Добавление модуля:**
```bash
curl -X POST http://localhost:8080/api/courses/1/modules \
  -H "Content-Type: application/json" \
  -d '{
  "title": "Модуль 3",
  "description": "Описание третьего модуля",
  "orderIndex": 3
}'

# Ответ: 201 Created
# {
#   "id": 3,
#   "title": "Модуль 3",
#   "description": "Описание третьего модуля",
#   "orderIndex": 3,
#   "courseId": 1,
#   "courseTitle": "Основы Hibernate и JPA"
# }
```

**Добавление урока:**
```bash
curl -X POST http://localhost:8080/api/modules/3/lessons \
  -H "Content-Type: application/json" \
  -d '{
  "title": "Урок 1",
  "content": "Контент урока",
  "videoUrl": "https://example.com/video"
}'

# Ответ: 201 Created
# {
#   "id": 5,
#   "title": "Урок 1",
#   "content": "Контент урока",
#   "videoUrl": "https://example.com/video",
#   "moduleId": 3,
#   "moduleTitle": "Модуль 3"
# }
```

### Запись на курс

**Записать студента:**
```bash
curl -X POST "http://localhost:8080/api/courses/1/enroll?userId=2"

# Ответ: 201 Created
# {
#   "id": 1,
#   "studentId": 2,
#   "studentName": "Анна Смирнова",
#   "courseId": 1,
#   "courseTitle": "Основы Hibernate и JPA",
#   "enrollDate": "2025-11-05",
#   "status": "Active"
# }
# При повторной попытке: 409 Conflict
```

**Отписать студента:**
```bash
curl -X DELETE "http://localhost:8080/api/courses/1/enroll?userId=2"

# Ответ: 204 No Content
```

### Задания и решения

**Создание задания:**
```bash
curl -X POST http://localhost:8080/api/lessons/1/assignments \
  -H "Content-Type: application/json" \
  -d '{
  "title": "Домашнее задание",
  "description": "Опишите концепции ORM",
  "maxScore": 100
}'

# Ответ: 201 Created
# {
#   "id": 2,
#   "title": "Домашнее задание",
#   "description": "Опишите концепции ORM",
#   "maxScore": 100,
#   "lessonId": 1,
#   "lessonTitle": "Что такое ORM?"
# }
```

**Сдача задания:**
```bash
curl -X POST http://localhost:8080/api/assignments/2/submit \
  -H "Content-Type: application/json" \
  -d '{
  "studentId": 2,
  "content": "Моё решение..."
}'

# Ответ: 201 Created
# {
#   "id": 1,
#   "studentId": 2,
#   "studentName": "Анна Смирнова",
#   "assignmentId": 2,
#   "assignmentTitle": "Домашнее задание",
#   "content": "Моё решение...",
#   "submittedAt": "2025-11-05T11:00:00Z",
#   "score": null,
#   "feedback": null
# }
# При повторной попытке: 409 Conflict
```

**Оценивание:**
```bash
curl -X POST http://localhost:8080/api/submissions/1/grade \
  -H "Content-Type: application/json" \
  -d '{
  "score": 85,
  "feedback": "Отличная работа!"
}'

# Ответ: 204 No Content
# Если score > maxScore: 400 Bad Request
```

### Квизы (тестирование знаний)

**Создание квиза:**
```bash
curl -X POST http://localhost:8080/api/modules/2/quiz \
  -H "Content-Type: application/json" \
  -d '{
  "title": "Тест по модулю",
  "timeLimitSeconds": 1800
}'

# Ответ: 201 Created
# {
#   "id": 2,
#   "title": "Тест по модулю",
#   "timeLimit": 1800,
#   "moduleId": 2,
#   "moduleTitle": "Продвинутые возможности Hibernate"
# }

# Примечание: модуль может иметь только один квиз (связь 1-1 optional).
# Для примера используется модуль 2, т.к. модуль 1 уже имеет квиз из демо-данных.
```

**Добавление вопроса:**
```bash
curl -X POST http://localhost:8080/api/quizzes/2/questions \
  -H "Content-Type: application/json" \
  -d '{
  "text": "Что такое ORM?"
}'

# Ответ: 201 Created
# {
#   "id": 3,
#   "text": "Что такое ORM?",
#   "quizId": 2,
#   "quizTitle": "Тест по модулю"
# }
```

**Добавление варианта ответа:**
```bash
curl -X POST http://localhost:8080/api/questions/3/options \
  -H "Content-Type: application/json" \
  -d '{
  "text": "Object-Relational Mapping",
  "isCorrect": true
}'

# Ответ: 201 Created
# {
#   "id": 7,
#   "text": "Object-Relational Mapping",
#   "isCorrect": true,
#   "questionId": 3,
#   "questionText": "Что такое ORM?"
# }
```

**Прохождение теста:**
```bash
curl -X POST http://localhost:8080/api/quizzes/1/take \
  -H "Content-Type: application/json" \
  -d '{
  "studentId": 2,
  "answersByQuestion": {
    "1": [1],
    "2": [5]
  }
}'

# Ответ: 201 Created
# {
#   "id": 1,
#   "studentId": 2,
#   "studentName": "Анна Смирнова",
#   "quizId": 1,
#   "quizTitle": "Тест по введению в ORM",
#   "score": 2,
#   "totalQuestions": 2,
#   "takenAt": "2025-11-05T08:00:00Z"
# }
```


### Обработка ошибок

- **400 Bad Request** - ошибки валидации, не найдено.
- **409 Conflict** - нарушение уникальности (повторная запись/сдача).
- **500 Internal Server Error** - внутренние ошибки.

Пример ответа при ошибке:
```json
{
  "status": 400,
  "message": "Validation failed",
  "timestamp": "2025-11-04T15:00:00Z",
  "fieldErrors": {
    "title": "Title is required"
  }
}
```


