package uts_agenda;

import java.util.ArrayList;
import java.util.List;

/**
 * Pengelola daftar agenda. Abstraksi CRUD.
 */
public class AgendaManager {
    private final ArrayList<Agenda> listAgenda = new ArrayList<>();

    public void tambahAgenda(Agenda a) {
        listAgenda.add(a);
    }

    public void editAgenda(int index, Agenda a) {
        if (index >= 0 && index < listAgenda.size()) {
            listAgenda.set(index, a);
        }
    }

    public void hapusAgenda(int index) {
        if (index >= 0 && index < listAgenda.size()) {
            listAgenda.remove(index);
        }
    }

    public List<Agenda> getAll() {
        // kembalikan salinan untuk mencegah modifikasi langsung
        return new ArrayList<>(listAgenda);
    }

    public int size() {
        return listAgenda.size();
    }

    public Agenda get(int index) {
        if (index >= 0 && index < listAgenda.size()) return listAgenda.get(index);
        return null;
    }

    public void clear() {
        listAgenda.clear();
    }
}
