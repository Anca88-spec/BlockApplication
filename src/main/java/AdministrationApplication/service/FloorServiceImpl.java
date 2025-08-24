package AdministrationApplication.service;

import AdministrationApplication.entity.Floor;
import AdministrationApplication.repository.FloorRepository;
import org.springframework.stereotype.Service;

@Service
public class FloorServiceImpl extends GenericServiceImpl<Floor, Long> implements FloorService {

    public FloorServiceImpl(FloorRepository repository) {
        super(repository);
    }
}

