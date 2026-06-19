import java.util.HashMap;
import java.util.Map;

public class UserPrototypeImpl implements UserPrototypeRegistry{

    Map<UserType,User> data=new HashMap<>();
    @Override
    public void addPrototype(User user) {
        data.put(user.getUserType(),user);

    }

    @Override
    public User getPrototype(UserType type) {
         return data.get(type);
    }

    @Override
    public User clone(UserType type) {
        return data.get(type).cloneObject();
    }
}
