/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for {@link Owner}
 */
class OwnerTests {

	private Owner owner;

	@BeforeEach
	void setup() {
		owner = new Owner();
		owner.setId(1);
		owner.setFirstName("John");
		owner.setLastName("Doe");
		owner.setAddress("123 Main St");
		owner.setCity("Anytown");
		owner.setTelephone("1234567890");
	}

	@Test
	void testAddNewPet() {
		Pet pet = new Pet();
		pet.setName("Fluffy");
		pet.setType(new PetType());

		owner.addPet(pet);

		assertThat(owner.getPets()).contains(pet);
		assertThat(owner.getPets()).hasSize(1);
	}

	@Test
	void testAddExistingPetNotAdded() {
		Pet pet = new Pet();
		pet.setId(1); // Setting ID makes it "existing" (not new)
		pet.setName("Fluffy");

		owner.addPet(pet);

		assertThat(owner.getPets()).doesNotContain(pet);
		assertThat(owner.getPets()).hasSize(0);
	}

	@Test
	void testGetPetByNameFound() {
		Pet pet = new Pet();
		pet.setName("Fluffy");
		owner.addPet(pet);

		Pet foundPet = owner.getPet("Fluffy");

		assertThat(foundPet).isEqualTo(pet);
	}

	@Test
	void testGetPetByNameNotFound() {
		Pet pet = new Pet();
		pet.setName("Fluffy");
		owner.addPet(pet);

		Pet foundPet = owner.getPet("Spot");

		assertThat(foundPet).isNull();
	}

	@Test
	void testGetPetByNameCaseInsensitive() {
		Pet pet = new Pet();
		pet.setName("Fluffy");
		owner.addPet(pet);

		Pet foundPet = owner.getPet("FLUFFY");

		assertThat(foundPet).isEqualTo(pet);
	}

	@Test
	void testGetPetByNameIgnoreNew() {
		Pet newPet = new Pet();
		newPet.setName("NewFluffy");
		owner.addPet(newPet);

		Pet existingPet = new Pet();
		existingPet.setId(1);
		existingPet.setName("OldFluffy");
		owner.addPet(existingPet);

		// Get by name ignoring new pets
		Pet foundPet = owner.getPet("NewFluffy", true);

		assertThat(foundPet).isNull();
	}

	@Test
	void testGetPetByNameIncludeNew() {
		Pet newPet = new Pet();
		newPet.setName("NewFluffy");
		owner.addPet(newPet);

		Pet foundPet = owner.getPet("NewFluffy", false);

		assertThat(foundPet).isEqualTo(newPet);
	}

	@Test
	void testGetPetByIdFound() {
		Pet pet = new Pet();
		pet.setId(5);
		pet.setName("Fluffy");
		pet.setType(new PetType());
		owner.getPets().add(pet); // Add directly to pets list since it has an ID (not
									// new)

		Pet foundPet = owner.getPet(5);

		assertThat(foundPet).isEqualTo(pet);
	}

	@Test
	void testGetPetByIdNotFound() {
		Pet pet = new Pet();
		pet.setId(5);
		pet.setName("Fluffy");
		owner.addPet(pet);

		Pet foundPet = owner.getPet(99);

		assertThat(foundPet).isNull();
	}

	@Test
	void testGetPetByIdIgnoresNewPets() {
		Pet newPet = new Pet();
		newPet.setName("NewFluffy");
		owner.addPet(newPet);

		Pet foundPet = owner.getPet(99);

		assertThat(foundPet).isNull();
	}

	@Test
	void testGetPetByIdOnlyFindsExisting() {
		Pet existingPet = new Pet();
		existingPet.setId(5);
		existingPet.setName("ExistingFluffy");
		owner.getPets().add(existingPet);

		Pet foundPet = owner.getPet(5);

		assertThat(foundPet).isEqualTo(existingPet);
	}

	@Test
	void testGetPetByNameWithNullName() {
		Pet pet = new Pet();
		pet.setName(null);
		owner.addPet(pet);

		Pet foundPet = owner.getPet("Fluffy");

		assertThat(foundPet).isNull();
	}

	@Test
	void testGetMultiplePets() {
		Pet pet1 = new Pet();
		pet1.setName("Fluffy");
		Pet pet2 = new Pet();
		pet2.setName("Spot");

		owner.addPet(pet1);
		owner.addPet(pet2);

		assertThat(owner.getPets()).hasSize(2);
		assertThat(owner.getPet("Fluffy")).isEqualTo(pet1);
		assertThat(owner.getPet("Spot")).isEqualTo(pet2);
	}

}
