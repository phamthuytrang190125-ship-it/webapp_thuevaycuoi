package webthuedocuoi.services;

import java.util.List;
import webthuedocuoi.model.DonDatLich;

public interface DonDatLichService {
    List<DonDatLich> getAll();
    void save(DonDatLich donDatLich);
}