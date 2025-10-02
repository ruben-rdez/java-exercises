import java.util.Objects;

public class Pet {

    private Long id;
    private String name;
    private String type;

    public Pet(Long id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public Pet(){
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) return true;
//        if (obj == null || getClass() != obj.getClass()) return false;
//        Pet pet = (Pet) obj;
//        return id != null && id.equals(pet.id);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, name, type);
//    }
}
