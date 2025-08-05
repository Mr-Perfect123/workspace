import { fireEvent, render, screen, waitFor } from "@testing-library/react";
import { MemoryRouter } from "react-router-dom";
import Home from "../components/Home";
import App from "../App";
import NavBar from "../components/NavBar";
import Footer from "../components/Footer";
import DisplayInstructor from "../components/DisplayInstructor";
import ApplyForm from "../components/ApplyForm";

test("renders_home_component_with_title_and_description", () => {
  render(
    <MemoryRouter>
      <Home />
    </MemoryRouter>
  );

  expect(screen.getByText("Welcome to the Dance Instructor Application")).toBeInTheDocument();
  expect(screen.getByText(/Join our community of skilled dance instructors and help others learn the art of movement!/)).toBeInTheDocument();
});

test("home_component_renders_become_a_dance_instructor_button_with_link_to_apply", () => {
  render(
    <MemoryRouter>
      <Home />
    </MemoryRouter>
  );

  // Check if the "Apply Now" button is rendered with the correct link
  const applyButton = screen.getByText("Become a Dance Instructor");

  expect(applyButton).toBeInTheDocument();
  expect(applyButton).toHaveAttribute("href", "/apply");
});

test("renders_navbar_in_App_component_with_links", () => {
  render(<App />);

  // Check if the component renders the title and links
  const titleElement = screen.getByText("Dance Instructor Application");
  const homeLink = screen.getByText("Home");
  const instructorDetailsLink = screen.getByText("Instructor Details");

  expect(titleElement).toBeInTheDocument();
  expect(homeLink).toBeInTheDocument();
  expect(instructorDetailsLink).toBeInTheDocument();
});

test("checks_link_destinations", () => {
  render(
    <MemoryRouter>
      <NavBar />
    </MemoryRouter>
  );

  // Check if the links have the correct destinations
  const homeLink = screen.getByText("Home");
  const instructorDetailsLink = screen.getByText("Instructor Details");

  expect(homeLink).toHaveAttribute("href", "/");
  expect(instructorDetailsLink).toHaveAttribute("href", "/getAllInstructors");
});

test("renders_footer_component_with_copyright_text", () => {
  render(<Footer />);

  // Check if the copyright text is rendered
  const copyrightText = screen.getByText(
    /© 2024 Dance Instructor Application. All rights reserved./i
  );

  expect(copyrightText).toBeInTheDocument();
});

test("fetching_and_displaying_instructor_applications", async () => {
  // Mocked data to simulate the response from the API
  const MOCK_DATA = [
    {
      name: "John Doe",
      teachingStyle: "Step-by-Step",
      danceSpecialty: "Hatha",
      availability: "Morning",
      phoneNumber: "1234567890",
    },
    {
      name: "Jane Smith",
      teachingStyle: "Online",
      danceSpecialty: "Vinyasa",
      availability: "Evening",
      phoneNumber: "0987654321",
    },
  ];

  // Mock the fetch function to return the mocked data
  const fetchMock = jest.spyOn(global, "fetch").mockResolvedValue({
    ok: true,
    json: () => Promise.resolve(MOCK_DATA),
  });

  render(<DisplayInstructor />);

  await new Promise((resolve) => setTimeout(resolve, 2000));

  // Check if each instructor is displayed in the table
  await waitFor(() => {
    MOCK_DATA.forEach((application) => {
      expect(screen.getByText(application.name)).toBeInTheDocument();
      expect(screen.getByText(application.teachingStyle)).toBeInTheDocument();
      expect(screen.getByText(application.danceSpecialty)).toBeInTheDocument();
      expect(screen.getByText(application.availability)).toBeInTheDocument();
      expect(screen.getByText(application.phoneNumber)).toBeInTheDocument();
    });
  });

  // Validate the fetch function call
  expect(fetchMock).toHaveBeenCalledWith(
    expect.stringContaining("/getAllInstructors"),
    expect.objectContaining({
      method: "GET",
      headers: {
        "Content-Type": "application/json",
      },
    })
  );
  fetchMock.mockRestore();
});

test('submits_valid_application_form', async () => {
  render(
    <MemoryRouter>
      <ApplyForm />
    </MemoryRouter>
  );

  // Fill in the form
  fireEvent.change(screen.getByLabelText('Name:'), { target: { value: 'John Doe' } });
  fireEvent.change(screen.getByLabelText('Teaching Style:'), { target: { value: 'Step-by-Step' } });
  fireEvent.change(screen.getByLabelText('Dance Specialty:'), { target: { value: 'Hatha' } });
  fireEvent.change(screen.getByLabelText('Availability:'), { target: { value: 'Morning' } });
  fireEvent.change(screen.getByLabelText('Phone Number:'), { target: { value: '1234567890' } });

  const fetchMock = jest.spyOn(global, 'fetch').mockResolvedValue({ ok: true });

  // Submit the form
  fireEvent.click(screen.getByText('Submit Application'));

  // Wait for the success modal to appear
  await waitFor(() => {
    expect(screen.getByText('Application submitted successfully!')).toBeInTheDocument();
  });

  fetchMock.mockRestore();
});


test('submits_invalid_application_form', () => {
  render(
    <MemoryRouter>
      <ApplyForm />
    </MemoryRouter>
  );

  // Attempt to submit without filling in the form
  const submitButton = screen.getByText('Submit Application');
  fireEvent.click(submitButton);

  // Check for validation error messages
  expect(screen.getByText('Name is required')).toBeInTheDocument();
  expect(screen.getByText('Teaching Style is required')).toBeInTheDocument();
  expect(screen.getByText('Dance specialty is required')).toBeInTheDocument();
  expect(screen.getByText('Availability is required')).toBeInTheDocument();
  expect(screen.getByText('Phone Number is required')).toBeInTheDocument();
});

test('checks_all_components_and_routes', () => {
  render(<App />);
  
  const homeLink = screen.getByText(/Home/i);
  fireEvent.click(homeLink);
  expect(screen.getByText('Welcome to the Dance Instructor Application')).toBeInTheDocument();
  
  const applyLink = screen.getByText('Become a Dance Instructor');
  fireEvent.click(applyLink);
  expect(screen.getByText('Apply to Become a Dance Instructor')).toBeInTheDocument(); // Updated to match title

  const instructorDetailsLink = screen.getByText('Instructor Details');
  fireEvent.click(instructorDetailsLink);
  expect(screen.getByText('Submitted Dance Instructor Applications')).toBeInTheDocument();
});
