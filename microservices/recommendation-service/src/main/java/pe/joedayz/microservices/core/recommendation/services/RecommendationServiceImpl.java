package pe.joedayz.microservices.core.recommendation.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RestController;
import pe.joedayz.microservices.api.core.recommendation.Recommendation;
import pe.joedayz.microservices.api.core.recommendation.RecommendationService;
import pe.joedayz.microservices.api.exceptions.InvalidInputException;
import pe.joedayz.microservices.util.http.ServiceUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Luis Balarezo
 **/
@RestController
public class RecommendationServiceImpl implements RecommendationService {

    public static final Logger logger = LoggerFactory.getLogger(RecommendationServiceImpl.class);

    private final ServiceUtil serviceUtil;

    public RecommendationServiceImpl(ServiceUtil serviceUtil) {
        this.serviceUtil = serviceUtil;
    }

    @Override
    public List<Recommendation> getRecommendations(int productId) {

        if (productId < 1) {
            throw new InvalidInputException("Invalid productId: " + productId);

        }

        if (productId == 13) {
            return new ArrayList<>();
        }

        List<Recommendation> recommendations = new ArrayList<>();
        recommendations.add(new Recommendation(productId, 1, "Author 1", 1, " Content 1", serviceUtil.getServiceAddress()));
        recommendations.add(new Recommendation(productId, 2, "Author 2", 2, " Content 2", serviceUtil.getServiceAddress()));
        recommendations.add(new Recommendation(productId, 3, "Author 3", 3, " Content 3", serviceUtil.getServiceAddress()));

        logger.debug("recommendations response size: {}", recommendations.size());

        return recommendations;

    }
}
