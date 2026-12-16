# CS 320 Portfolio: Software Testing, Automation, and QA

## What's in this repo

**Project One (Contact Service):** Contact.java, ContactService.java, ContactTest.java, ContactServiceTest.java

**Project Two:** Summary and reflections report

Together these show how I write unit tests from requirements, choose testing approaches, and check that code actually does what it's supposed to.

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I start with the requirements and write tests for each one. For every field I test a good value and a bad value (nulls, too long, wrong format). I also test the edges, like 10 vs. 11 character IDs. I use JaCoCo to see what my tests miss, but coverage alone doesn't prove much. What matters is that each test checks a real result with assertEquals or assertThrows. One example is the test that makes sure a failed update leaves a Contact unchanged. For security, input validation is the first line of defense, so bad data gets rejected right away. I haven't done real security testing yet (injection, etc.), and that's something I'd add on a bigger project.

### How do I interpret user needs and incorporate them into a program?

I treat the requirements as the source of truth. If a phone number has to be exactly 10 digits, that becomes specific tests for too short, too long, and non-digits. I write tests from the requirements, not from my own code, because I know how I think the code works and that makes me biased. Another person reviewing my work would help with that too.

### How do I approach designing software?

I keep things simple. Small classes, validation in the domain objects, and separate service classes for add, remove, and update. I try to write tests while I write the code, not after, so I don't build up technical debt. I'm also careful about edge cases like partial updates, where bad input could change some fields before failing. Checking everything first and only then calling the setters fixed that.

### How this connects to my goals

I want to work in health software, where bad or incomplete data can cause real problems. Working in a pharmacy, I've seen how much a small data mistake can matter. Habits like validating every input, testing the edge cases, and making sure a failed update doesn't leave records half changed are ones I plan to carry into that kind of work.
