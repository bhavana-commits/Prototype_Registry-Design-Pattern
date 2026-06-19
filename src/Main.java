//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        User u1=new User(1,"Bob","bob@email.com",12,UserType.READER);
        User u2=new User(2,"Alice","alice@email.com",12,UserType.WRITER);
        User u3=new User(3,"Mark","mark@email.com",12,UserType.ADMIN);

        /*User u2=u1.cloneObject();
        u2.setUserType(UserType.WRITER);
        u2.setUsername("Alice");
        u2.setUserId(2);
        System.out.println(u1.toString());
        System.out.println(u2.toString());*/

        UserPrototypeRegistry registry=new UserPrototypeImpl();

        registry.addPrototype(u1);
        registry.addPrototype(u2);
        registry.addPrototype(u3);

        User reader=registry.getPrototype(UserType.READER);
        User reader2=registry.clone(UserType.READER);

        System.out.println(reader.toString());
        System.out.println(reader2.toString());


        reader2.setAge(14);
        System.out.println(reader2.toString());




    }
}