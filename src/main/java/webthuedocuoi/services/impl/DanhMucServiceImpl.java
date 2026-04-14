package webthuedocuoi.services.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import webthuedocuoi.model.DanhMuc;
import webthuedocuoi.repository.DanhMucRepository;
import webthuedocuoi.services.DanhMucService;

@Service
public class DanhMucServiceImpl implements DanhMucService {

    @Autowired
    private DanhMucRepository repo;

    @Override
    public List<DanhMuc> getAll() {
        return repo.findAll();
    }
}