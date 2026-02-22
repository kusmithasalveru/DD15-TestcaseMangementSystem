package com.tcm.backend.tdd.service;

import com.tcm.backend.dto.TestCaseRequest;
import com.tcm.backend.dto.TestCaseResponse;
import com.tcm.backend.entity.Priority;
import com.tcm.backend.entity.TestCase;
import com.tcm.backend.entity.TestCaseStatus;
import com.tcm.backend.exception.ResourceNotFoundException;
import com.tcm.backend.repository.TestCaseRepository;
import com.tcm.backend.serviceImpl.TestCaseServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * TDD unit tests for TestCaseService (RED → GREEN → REFACTOR).
 */
@ExtendWith(MockitoExtension.class)
class TestCaseServiceTest {

    @Mock
    private TestCaseRepository testCaseRepository;

    @InjectMocks
    private TestCaseServiceImpl testCaseService;

    private TestCaseRequest request;
    private TestCase entity;

    @BeforeEach
    void setUp() {
        request = new TestCaseRequest();
        request.setTitle("Unit Test Case");
        request.setModule("Auth");
        request.setPreconditions("None");
        request.setSteps("Step 1");
        request.setExpectedResult("OK");
        request.setPriority(Priority.HIGH);

        entity = TestCase.builder()
                .id(1L)
                .title(request.getTitle())
                .module(request.getModule())
                .preconditions(request.getPreconditions())
                .steps(request.getSteps())
                .expectedResult(request.getExpectedResult())
                .priority(request.getPriority())
                .status(TestCaseStatus.PENDING)
                .build();
    }

    @Test
    @DisplayName("Create test case should save and return response with PENDING status")
    void create_shouldSaveAndReturnResponse() {
        when(testCaseRepository.save(any(TestCase.class))).thenReturn(entity);

        TestCaseResponse response = testCaseService.create(request);

        assertThat(response).isNotNull();
        assertThat(response.getTitle()).isEqualTo("Unit Test Case");
        assertThat(response.getStatus()).isEqualTo(TestCaseStatus.PENDING);
        assertThat(response.getPriority()).isEqualTo(Priority.HIGH);
        verify(testCaseRepository).save(any(TestCase.class));
    }

    @Test
    @DisplayName("Find by id should return response when exists")
    void findById_shouldReturnWhenExists() {
        when(testCaseRepository.findById(1L)).thenReturn(Optional.of(entity));

        TestCaseResponse response = testCaseService.findById(1L);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getTitle()).isEqualTo("Unit Test Case");
        verify(testCaseRepository).findById(1L);
    }

    @Test
    @DisplayName("Find by id should throw when not found")
    void findById_shouldThrowWhenNotFound() {
        when(testCaseRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> testCaseService.findById(999L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(testCaseRepository).findById(999L);
    }

    @Test
    @DisplayName("Find all with search and status should return page")
    void findAll_shouldReturnPage() {
        Pageable pageable = PageRequest.of(0, 10);
        when(testCaseRepository.findBySearchAndStatus(eq("Auth"), eq(TestCaseStatus.PENDING), eq(pageable)))
                .thenReturn(new PageImpl<>(List.of(entity), pageable, 1));

        Page<TestCaseResponse> page = testCaseService.findAll("Auth", TestCaseStatus.PENDING, pageable);

        assertThat(page.getContent()).hasSize(1);
        assertThat(page.getContent().get(0).getTitle()).isEqualTo("Unit Test Case");
        verify(testCaseRepository).findBySearchAndStatus(eq("Auth"), eq(TestCaseStatus.PENDING), eq(pageable));
    }

    @Test
    @DisplayName("Delete by id should call repository")
    void deleteById_shouldCallRepository() {
        when(testCaseRepository.existsById(1L)).thenReturn(true);
        doNothing().when(testCaseRepository).deleteById(1L);

        testCaseService.deleteById(1L);

        verify(testCaseRepository).existsById(1L);
        verify(testCaseRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Delete by id should throw when not found")
    void deleteById_shouldThrowWhenNotFound() {
        when(testCaseRepository.existsById(999L)).thenReturn(false);

        assertThatThrownBy(() -> testCaseService.deleteById(999L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(testCaseRepository).existsById(999L);
        verify(testCaseRepository, never()).deleteById(any());
    }
}
