package com.paves.rms.config;

import com.paves.rms.entity.*;
import com.paves.rms.entity.Bench.BenchStatus;
import com.paves.rms.entity.Demand.DemandStatus;
import com.paves.rms.entity.Project.ProjectStatus;
import com.paves.rms.entity.Resource.AvailabilityStatus;
import com.paves.rms.entity.Skill.ProficiencyLevel;
import com.paves.rms.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final ResourceRepository resourceRepository;
    private final SkillRepository skillRepository;
    private final ResourceSkillRepository resourceSkillRepository;
    private final ProjectRepository projectRepository;
    private final AllocationRepository allocationRepository;
    private final BenchRepository benchRepository;
    private final DemandRepository demandRepository;

    @Override
    public void run(String... args) {
        if (resourceRepository.count() > 0) {
            log.info("Seed data already exists, skipping.");
            return;
        }
        log.info("Seeding RMS demo data...");
        seedResources();
        log.info("RMS demo data seeded successfully.");
    }

    private void seedResources() {
        // Skills
        Skill java = skillRepository.save(Skill.builder().skillName("Java").proficiencyLevel(ProficiencyLevel.EXPERT).build());
        Skill spring = skillRepository.save(Skill.builder().skillName("Spring Boot").proficiencyLevel(ProficiencyLevel.ADVANCED).build());
        Skill react = skillRepository.save(Skill.builder().skillName("React").proficiencyLevel(ProficiencyLevel.ADVANCED).build());
        Skill python = skillRepository.save(Skill.builder().skillName("Python").proficiencyLevel(ProficiencyLevel.INTERMEDIATE).build());
        Skill aws = skillRepository.save(Skill.builder().skillName("AWS").proficiencyLevel(ProficiencyLevel.ADVANCED).build());
        Skill angular = skillRepository.save(Skill.builder().skillName("Angular").proficiencyLevel(ProficiencyLevel.INTERMEDIATE).build());
        Skill devops = skillRepository.save(Skill.builder().skillName("DevOps").proficiencyLevel(ProficiencyLevel.ADVANCED).build());
        Skill ml = skillRepository.save(Skill.builder().skillName("Machine Learning").proficiencyLevel(ProficiencyLevel.INTERMEDIATE).build());

        // Resources
        Resource r1 = resourceRepository.save(Resource.builder().employeeName("Arjun Sharma").designation("Senior Java Developer").experienceYears(7).department("Engineering").availabilityStatus(AvailabilityStatus.ALLOCATED).build());
        Resource r2 = resourceRepository.save(Resource.builder().employeeName("Priya Nair").designation("Full Stack Developer").experienceYears(4).department("Engineering").availabilityStatus(AvailabilityStatus.BENCH).build());
        Resource r3 = resourceRepository.save(Resource.builder().employeeName("Kiran Reddy").designation("DevOps Engineer").experienceYears(5).department("Infrastructure").availabilityStatus(AvailabilityStatus.ALLOCATED).build());
        Resource r4 = resourceRepository.save(Resource.builder().employeeName("Sneha Patel").designation("Frontend Developer").experienceYears(3).department("Engineering").availabilityStatus(AvailabilityStatus.AVAILABLE).build());
        Resource r5 = resourceRepository.save(Resource.builder().employeeName("Rohit Verma").designation("Data Scientist").experienceYears(4).department("Analytics").availabilityStatus(AvailabilityStatus.BENCH).build());
        Resource r6 = resourceRepository.save(Resource.builder().employeeName("Deepa Krishnan").designation("Tech Lead").experienceYears(9).department("Engineering").availabilityStatus(AvailabilityStatus.ALLOCATED).build());
        Resource r7 = resourceRepository.save(Resource.builder().employeeName("Amit Joshi").designation("Java Developer").experienceYears(2).department("Engineering").availabilityStatus(AvailabilityStatus.AVAILABLE).build());
        Resource r8 = resourceRepository.save(Resource.builder().employeeName("Meera Bose").designation("Cloud Architect").experienceYears(8).department("Infrastructure").availabilityStatus(AvailabilityStatus.ALLOCATED).build());

        // ResourceSkills
        resourceSkillRepository.saveAll(List.of(
                ResourceSkill.builder().resource(r1).skill(java).yearsOfExperience(7).build(),
                ResourceSkill.builder().resource(r1).skill(spring).yearsOfExperience(5).build(),
                ResourceSkill.builder().resource(r2).skill(react).yearsOfExperience(4).build(),
                ResourceSkill.builder().resource(r2).skill(java).yearsOfExperience(2).build(),
                ResourceSkill.builder().resource(r3).skill(devops).yearsOfExperience(5).build(),
                ResourceSkill.builder().resource(r3).skill(aws).yearsOfExperience(4).build(),
                ResourceSkill.builder().resource(r4).skill(react).yearsOfExperience(3).build(),
                ResourceSkill.builder().resource(r4).skill(angular).yearsOfExperience(2).build(),
                ResourceSkill.builder().resource(r5).skill(python).yearsOfExperience(4).build(),
                ResourceSkill.builder().resource(r5).skill(ml).yearsOfExperience(3).build(),
                ResourceSkill.builder().resource(r6).skill(java).yearsOfExperience(9).build(),
                ResourceSkill.builder().resource(r6).skill(spring).yearsOfExperience(7).build(),
                ResourceSkill.builder().resource(r7).skill(java).yearsOfExperience(2).build(),
                ResourceSkill.builder().resource(r7).skill(spring).yearsOfExperience(1).build(),
                ResourceSkill.builder().resource(r8).skill(aws).yearsOfExperience(8).build(),
                ResourceSkill.builder().resource(r8).skill(devops).yearsOfExperience(6).build()
        ));

        // Projects
        Project p1 = projectRepository.save(Project.builder().projectName("Banking Portal Modernization").clientName("HDFC Bank").status(ProjectStatus.ACTIVE).build());
        Project p2 = projectRepository.save(Project.builder().projectName("E-Commerce Platform").clientName("ShopEasy Pvt Ltd").status(ProjectStatus.ACTIVE).build());
        Project p3 = projectRepository.save(Project.builder().projectName("Cloud Migration Initiative").clientName("TechCorp Inc").status(ProjectStatus.ACTIVE).build());
        Project p4 = projectRepository.save(Project.builder().projectName("AI Analytics Dashboard").clientName("DataVision Ltd").status(ProjectStatus.PIPELINE).build());
        Project p5 = projectRepository.save(Project.builder().projectName("Legacy ERP Migration").clientName("ManufactureCo").status(ProjectStatus.COMPLETED).build());

        // Allocations
        allocationRepository.saveAll(List.of(
                Allocation.builder().resource(r1).project(p1).allocationPercentage(100).build(),
                Allocation.builder().resource(r6).project(p1).allocationPercentage(80).build(),
                Allocation.builder().resource(r6).project(p2).allocationPercentage(20).build(),
                Allocation.builder().resource(r3).project(p3).allocationPercentage(100).build(),
                Allocation.builder().resource(r8).project(p3).allocationPercentage(100).build()
        ));

        // Bench
        benchRepository.saveAll(List.of(
                Bench.builder().resource(r2).status(BenchStatus.READY).build(),
                Bench.builder().resource(r5).status(BenchStatus.TRAINING).build()
        ));

        // Demands
        demandRepository.saveAll(List.of(
                Demand.builder().requiredSkill("Java").requiredExperience(5).requiredResources(2).status(DemandStatus.OPEN).build(),
                Demand.builder().requiredSkill("React").requiredExperience(3).requiredResources(1).status(DemandStatus.OPEN).build(),
                Demand.builder().requiredSkill("Machine Learning").requiredExperience(4).requiredResources(2).status(DemandStatus.IN_PROGRESS).build(),
                Demand.builder().requiredSkill("AWS").requiredExperience(5).requiredResources(1).status(DemandStatus.FULFILLED).build(),
                Demand.builder().requiredSkill("DevOps").requiredExperience(3).requiredResources(2).status(DemandStatus.OPEN).build()
        ));
    }
}
