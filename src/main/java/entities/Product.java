package entities;


    import javax.persistence.*;

@Entity
    public class Product {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        @ManyToOne
        @JoinColumn(name = "category_id")
        private Category category;
        private String name;
        private double price;

        public Product() {

        }

        public void setId(int id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }
        public Category getCategory() { return category; }
        public void setCategory(Category category) { this.category = category; }

        public double getPrice() {
            return price;
        }
// Getters et Setters
    }
