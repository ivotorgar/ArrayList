import java.util.ArrayList;

public class TelefonoMovil {
    private String myNumber;
    private ArrayList<Contacto> myContacts;

    public TelefonoMovil(String myNumber) {
        this.myNumber = myNumber;
        myContacts = new ArrayList<>();
    }

    public boolean addNewContact(Contacto contacto) {
        for (Contacto c : myContacts) { // recorremos el Array para saber si ya existe ese contacto
            if (c.getName().equals(contacto.getName())) {
                return false;
            }
        }
        myContacts.add(contacto);
        return true; // si el contacto no existia antes se añade ahora
    }


    public boolean removeContact(Contacto contacto) {
        return myContacts.remove(contacto);
    }


    public Contacto queryContact(String nombre) {
        for (Contacto c : myContacts) {
            if (c.getName().equals(nombre)) {
                return c;
            }
        }
        return null; // devuelve null si el contaco no se ha encontrado mediante nombre
    }

    public void printContacts() {
        for (Contacto c : myContacts) {
            System.out.println(c.getName() + ": " + c.getPhoneNumber());
        }
    }

    private int encontrarContacto(Contacto contacto) {
        return myContacts.indexOf(contacto);
    }

}
