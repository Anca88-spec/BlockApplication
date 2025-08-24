package AdministrationApplication.service;

import AdministrationApplication.entity.Apartment;
import AdministrationApplication.entity.Block;
import AdministrationApplication.repository.BlockRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlockServiceImpl extends GenericServiceImpl<Block, Long> implements BlockService {

    public BlockServiceImpl(BlockRepository repository) {
        super(repository);
    }
}

