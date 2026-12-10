package desk.context;

import desk.model.Advertisement;
import desk.model.User;

public class ScenarioContext {
    private User user;
    private Advertisement original;
    private Advertisement updated;

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Advertisement getOriginal() { return original; }
    public void setOriginal(Advertisement original) { this.original = original; }
    public Advertisement getUpdated() { return updated; }
    public void setUpdated(Advertisement updated) { this.updated = updated; }
}
