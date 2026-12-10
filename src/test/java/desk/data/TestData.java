package desk.data;

import desk.model.Advertisement;
import desk.model.User;
import java.util.UUID;

public class TestData {
    private String uniqueId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public User newUser() {
        return new User("qa." + uniqueId() + "@example.com", "Qa!7" + uniqueId().substring(0, 12));
    }

    public Advertisement newAdvertisement() {
        return new Advertisement("Тестовое объявление " + uniqueId().substring(0, 12),
                "Тестовое описание товара в хорошем состоянии.", 1500);
    }

    public Advertisement updatedAdvertisement() {
        return new Advertisement("Обновлённое объявление " + uniqueId().substring(0, 12),
                "Обновлённое описание тестового товара.", 2300);
    }
}
