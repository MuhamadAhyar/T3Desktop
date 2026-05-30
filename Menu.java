import java.util.ArrayList;

public class Menu {

    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }

    public void tampilkanMenu() {

        System.out.println("\n===== DAFTAR MENU =====");

        for (int i = 0; i < daftarMenu.size(); i++) {

            System.out.print((i + 1) + ". ");

            daftarMenu.get(i).tampilMenu();
        }
    }

    public MenuItem getMenu(int index) {

        if (index < 0 || index >= daftarMenu.size()) {
            throw new IndexOutOfBoundsException(
                    "Menu tidak ditemukan");
        }

        return daftarMenu.get(index);
    }
}