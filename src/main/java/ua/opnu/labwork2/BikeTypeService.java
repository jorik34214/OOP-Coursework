package ua.opnu.labwork2;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BikeTypeService {
    private final BikeTypeRepository bikeTypeRepository;

    public BikeTypeService(BikeTypeRepository bikeTypeRepository) {
        this.bikeTypeRepository = bikeTypeRepository;
    }

    public BikeType createBikeType(BikeType type) {
        return bikeTypeRepository.save(type);
    }

    public List<BikeType> getAllBikeTypes() {
        return bikeTypeRepository.findAll();
    }

    public BikeType getBikeTypeById(Long id) {
        return bikeTypeRepository.findById(id).orElseThrow();
    }

    public void deleteBikeType(Long id) {
        bikeTypeRepository.deleteById(id);
    }
}
