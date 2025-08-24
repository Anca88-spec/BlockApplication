package AdministrationApplication.service;

import AdministrationApplication.entity.Stair;
import AdministrationApplication.repository.StairRepository;
import org.springframework.stereotype.Service;

@Service
public class StairServiceImpl extends GenericServiceImpl<Stair, Long> implements StairService {

    public StairServiceImpl(StairRepository repository) {
        super(repository);
    }
}

