# Language — ASD-STE100 Simplified Technical English

Use ASD-STE100 Issue 9 (2025) for human-readable prose in documentation, comments, diagnostics, commit messages, and chat responses.
Apply the rules to prose in code and generated artifacts when this does not change program behavior.
Keep code syntax, identifiers, API names, required string values, quoted source text, and defined technical terms unchanged.

This guide is a short project reference, not a substitute for the full standard or its dictionary.
Use the official source links below to resolve questions that this guide does not cover.

## Writing Rules

### Words and terminology

- Use dictionary words only with their approved part of speech, meaning, and forms. (Rules 1.1–1.4)
- Use consistent technical nouns for the same item. Use project, industry, or subject-field terms when needed. (Rules 1.5–1.11, 9.4)
- Use technical verbs only as the standard defines them. Do not use technical nouns as verbs or technical verbs as nouns. (Rules 1.7, 1.12–1.13)
- Use American English spelling unless an official directive requires another form. (Rule 1.14)
- Use an approved verb for an action, not a noun. Write “Compress the file,” not “Perform compression of the file.” (Rule 3.7)
- Do not combine words to make a phrasal verb unless the standard approves that use. (Rule 9.3)

### Verbs and voice

- Use the dictionary-approved verb forms and the forms listed in Rule 3.2: infinitive, imperative, simple present, simple past, simple future, and past participle as an adjective. (Rules 3.1–3.3)
- Do not use auxiliary verbs to make complex verb forms. Use “The parser reads the token,” not “The parser has read the token.” (Rule 3.4)
- Use “-ing” verb forms only as technical nouns or as modifiers in technical nouns. (Rule 3.5)
- Use active voice. In descriptive text, use passive voice only when the agent is unknown. (Rule 3.6)
- Use modal verbs only with their approved forms and meanings. For example, use “can” for possibility, “must” for obligation, and “will” for simple future. Do not use “could” to show possibility. (Rule 3.2; Part 2, Dictionary)

### Sentences and paragraphs

- Write clear sentences. Do not omit words or use contractions to make a sentence shorter. Use a vertical list for complex text. (Rules 4.1–4.3)
- Use connecting words for related sentences. Use an article or demonstrative adjective before a noun when applicable. (Rules 4.4–4.5)
- Write no more than 20 words in each procedural sentence. Write one instruction per sentence unless multiple actions occur at the same time. Use the imperative form for instructions. (Rules 5.1–5.3)
- Write no more than 25 words in each descriptive sentence. Keep one topic in each paragraph, with no more than six sentences in a paragraph. (Rules 6.3, 6.5–6.6)
- Use a different sentence structure when a word-for-word replacement does not make the text clear. (Rule 9.1)

## Examples

**Good:**

- “The parser reads the instruction mnemonic.”
- “Regenerate the parser after you change the grammar file.”
- “The device displays the register value.”

**Not good:**

- “The instruction mnemonic is read by the parser.” (passive voice)
- “The parser has read the token.” (complex verb form)
- “Perform compression of the file.” (noun used instead of an action verb)

## References

- [ASD-STE100 Issue 9 (official PDF)](https://www.asd-ste100.org/assets/files/ASD-STE100_ISSUE9.pdf) — the full standard and dictionary, published January 15, 2025.
- [About ASD-STE100](https://www.asd-ste100.org/about_STE.html) — official overview of the rules, dictionary, and terminology.
- [ASD-STE100 FAQ](https://www.asd-ste100.org/STE_faq.html) — official answers about the standard and its use.