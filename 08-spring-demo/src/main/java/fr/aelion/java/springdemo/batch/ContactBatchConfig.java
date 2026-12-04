package fr.aelion.java.springdemo.batch;

import fr.aelion.java.springdemo.batch.models.ContactBatch;
import fr.aelion.java.springdemo.entity.Contact;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
public class ContactBatchConfig {

    @Bean
    public FlatFileItemReader<ContactBatch> reader() {
        return new FlatFileItemReaderBuilder<ContactBatch>()
                .name("personItemReader")
                .resource(new ClassPathResource("data/sample-data.csv"))
                .delimited()
                .names("firstname", "lastname")
                .targetType(ContactBatch.class)
                .build();
    }

    @Bean
    public ContactItemProcessor processor() {
        return new ContactItemProcessor();
    }

    @Bean
    public JdbcBatchItemWriter<Contact> writer(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<Contact>()
                .sql("INSERT INTO contact (firstname, lastname) VALUES (:firstname, :lastname)")
                .dataSource(dataSource)
                .beanMapped()
                .build();
    }

    @Bean
    public Job importUserJob(JobRepository jobRepository, Step step1, JobCompletionNotificationListener listener) {
        return new JobBuilder(jobRepository)
                .listener(listener)
                .start(step1)
                .build();
    }

    @Bean
    public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager,
                      FlatFileItemReader<ContactBatch> reader, ContactItemProcessor processor, JdbcBatchItemWriter<Contact> writer) {
        return new StepBuilder(jobRepository)
                .<ContactBatch, Contact>chunk(3)
                .transactionManager(transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

}

