package kz.kbtu.hello.entity;

public class User {
    private Long id;
    private String name;
    private int age;

    public User(){
    }
    // 2. КОНСТРУКТОР — метод, который создаёт объект и заполняет поля
    public User(Long id, String name, int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // 3. ГЕТТЕРЫ — методы, которые возвращают значения полей
    public Long getId() {return id;}
    public String getName() {return name;}
    public int getAge() {return age;}


    public void setId(Long id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setAge(int age) {this.age = age; }
}


