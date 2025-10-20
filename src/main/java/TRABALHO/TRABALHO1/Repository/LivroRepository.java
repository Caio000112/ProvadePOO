package TRABALHO.TRABALHO1.Repository;

import TRABALHO.TRABALHO1.Entity.LivroEntity;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivroEntity, Long> {
}
