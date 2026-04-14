package webthuedocuoi.services.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import webthuedocuoi.model.DonDatLich;
import webthuedocuoi.repository.DonDatLichRepository;
import webthuedocuoi.services.DonDatLichService;

@Service
public class DonDatLichServiceImpl implements DonDatLichService {

    @Autowired
    private DonDatLichRepository repo;

    @Override
    public List<DonDatLich> getAll() {
        return repo.findAll();
    }

    @Override
    public void save(DonDatLich donDatLich) {
        repo.save(donDatLich);
    }
}