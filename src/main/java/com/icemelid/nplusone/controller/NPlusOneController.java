
package com.icemelid.nplusone.controller;

import com.icemelid.nplusone.service.strategy.BatchSizeService;
import com.icemelid.nplusone.service.strategy.EntityGraphService;
import com.icemelid.nplusone.service.strategy.JoinFetchService;
import com.icemelid.nplusone.service.strategy.NPlusOneBaselineService;

import jakarta.persistence.EntityManagerFactory;

import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.icemelid.nplusone.service.strategy.DtoProjectionService;

@RestController
@RequestMapping("/api/n-plus-one")
public class NPlusOneController {

        private final NPlusOneBaselineService baselineService;
        private final Statistics statistics;
        private final JoinFetchService joinFetchService;
        private final EntityGraphService entityGraphService;
        private final BatchSizeService batchSizeService;
        private final DtoProjectionService dtoProjectionService;

    public NPlusOneController(
        NPlusOneBaselineService baselineService,
        EntityManagerFactory entityManagerFactory,
        JoinFetchService joinFetchService,
        EntityGraphService entityGraphService,
        BatchSizeService batchSizeService,
        DtoProjectionService dtoProjectionService) {

        this.baselineService = baselineService;

        SessionFactory sessionFactory =
                entityManagerFactory.unwrap(SessionFactory.class);

        this.statistics = sessionFactory.getStatistics();

        this.joinFetchService = joinFetchService;
        this.entityGraphService = entityGraphService;
        this.batchSizeService = batchSizeService;
        this.dtoProjectionService = dtoProjectionService;
    }

    @GetMapping("/baseline")
    public BaselineResponse executeBaseline() {

        // Reset statistics to isolate this experiment.
        statistics.clear();

        baselineService.execute();

        long sqlStatements =
                statistics.getPrepareStatementCount();

        return new BaselineResponse(
                "N+1 Baseline",
                sqlStatements
        );
    }


    @GetMapping("/join-fetch")
    public BaselineResponse executeJoinFetch() {

        statistics.clear();

        joinFetchService.execute();

        return new BaselineResponse(
                "JOIN FETCH",
                statistics.getPrepareStatementCount()
        );
    }

    @GetMapping("/entity-graph")
    public BaselineResponse executeEntityGraph() {

        statistics.clear();

        entityGraphService.execute();

        return new BaselineResponse(
                "ENTITY GRAPH",
                statistics.getPrepareStatementCount()
        );
    }    

    @GetMapping("/batch-size")
    public BaselineResponse executeBatchSize() {

        statistics.clear();

        batchSizeService.execute();

        return new BaselineResponse(
                "BATCH SIZE",
                statistics.getPrepareStatementCount()
        );
    }    

        @GetMapping("/dto-projection")
                public BaselineResponse executeDtoProjection() {

                statistics.clear();

                dtoProjectionService.execute();

                return new BaselineResponse(
                        "DTO PROJECTION",
                        statistics.getPrepareStatementCount()
                );
        }    

    public record BaselineResponse(
            String strategy,
            long sqlStatements
    ) {}
}
