public class Car {
    private String make;
    private String model;
    private int year;
    private double price;

    /**
     * Implementamos la clase Car que recibe los diferentes atributos del coche
     * 
     * @param make la marca del coche
     * @param model el modelo del coche
     * @param year el año de fabricación del coche
     * @param price el precio del coche
     */
    public Car(String make, String model, int year, double price) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
    }
    /**
     * Devuelve la marca del coche.
     * 
     */
    public String getMake() {
        return make;
    }
    /**
     * Establece la marca del coche.
     * 
     */
    public void setMake(String make) {
        this.make = make;
    }
    /**
     * Devuelve el modelo del coche.
     * 
     */
    public String getModel() {
        return model;
    }
    /**
     * Establecemos el modelo del coche.
     * 
     */
    public void setModel(String model) {
        this.model = model;
    }
    /**
     * Devuelve el año de fabricación del coche.
     * 
     */
    public int getYear() {
        return year;
    }
    /**
     * Establecemos el año de fabricación del coche.
     * 
     */
    public void setYear(int year) {
        this.year = year;
    }
    /**
     * Devuelve el precio del coche.
     * 
     */
    public double getPrice() {
        return price;
    }
    /**
     * Establecemos el precio del coche.
     * 
     */
    public void setPrice(double price) {
        this.price = price;
    }
    /**
     * Hace una descripción de los atributos del coche.
     * 
     * <h4>Ejemplo de Salida<h4>
     * <p>
     * <p>
     * A continuación se muestra un ejemplo:
     * </p>
     * The car is a 2004 Renault Megane priced at $11900.0
     * </p>
     *
     * @return Una cadena con el año, la marca, el modelo y el precio
     */
    public String carDescription() {
        return "The car is a " + year + " " + make + " " + model + " priced at $" + price;
    }
    /**
     * Devuelve la decripción en texto del coche.
     *
     * @return La descripción del automóvil
     */
    @Override
    public String toString() {
        return carDescription();
    }
    /**
     * Le damos el valor de la clase Car que contiene la información del coche a la variable car y la imprimimos por pantalla
     * @param args
     */
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Corolla", 2025, 26800);
        System.out.println(car);
    }
}