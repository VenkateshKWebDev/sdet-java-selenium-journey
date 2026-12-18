package day02.JavaDrills;
//
//public class TestUser {
//    private String username;
//    private String role;
//
//    public String getRole() {
//        return role;
//    }
//    public String getUsername()
//    {
//        return username;
//    }
//    TestUser(String username,String role)
//    {
//        if(role.equals("ADMIN")||role.equals("QA"))
//        {
//            this.username=username;
//            this.role=role;
//        }
//        else
//        {
//            System.out.println("Invalid Role");
//        }
//
//    }
//
//    public static void main(String[] args)
//    {
//           TestUser User1=new TestUser("Tyson","ADMIN");
//           TestUser User2=new TestUser("Mike","Developer");
//    }
//}

public class TestUser {
    private String username;
    private String role;

    public TestUser(String username, String role) {
        this.username = username;
        setRole(role); // Reuses the validation logic
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        if ("ADMIN".equals(role) || "QA".equals(role)) {
            this.role = role;
        } else {
            System.out.println("Invalid role: " + role);
        }
    }

    public static void main(String[] args) {
        TestUser user1 = new TestUser("Tyson", "ADMIN");
        System.out.println(user1.getUsername() + " -> " + user1.getRole());

        TestUser user2 = new TestUser("Mike", "Developer");
        user2.setRole("QA"); // Now you can safely update it
        System.out.println(user2.getUsername() + " -> " + user2.getRole());
    }
}

