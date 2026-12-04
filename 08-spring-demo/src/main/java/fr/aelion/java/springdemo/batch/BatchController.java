package fr.aelion.java.springdemo.batch;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/batch")
@Tag(name = "Batch")
public class BatchController {

    private final JobOperator jobOperator;
    private final Job importUserJob;

    public BatchController(JobOperator jobOperator, Job importUserJob) {
        this.jobOperator = jobOperator;
        this.importUserJob = importUserJob;
    }

    @Operation(summary = "Import data/sample-data.csv into the contact table")
    @PostMapping("/contacts")
    public Map<String, Object> importContacts() throws Exception {
        // A job instance is identified by its parameters: a completed instance can't run twice,
        // so a new timestamp each call makes a new instance.
        JobParameters params = new JobParametersBuilder()
                .addLong("startedAt", System.currentTimeMillis())
                .toJobParameters();
        JobExecution execution = jobOperator.start(importUserJob, params);
        return Map.of(
                "executionId", execution.getId(),
                "status", execution.getStatus().toString(),
                "exitCode", execution.getExitStatus().getExitCode());
    }
}
